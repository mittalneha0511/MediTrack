package com.airtribe.meditrack.service;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.*;
import com.airtribe.meditrack.entity.*;
import com.airtribe.meditrack.exception.*;
import com.airtribe.meditrack.util.DataStore;
import static com.airtribe.meditrack.constants.Constants.SLOT_MINUTES;

public final class AppointmentService implements Serializable {
    private final DataStore<Appointment> visits = new DataStore<>();
    private final DoctorService doctors;
    private final PatientService patients;

    public AppointmentService(DoctorService doctors, PatientService patients) {
        this.doctors = doctors;
        this.patients = patients;
    }

    /** Adjacent intervals are allowed. Cancelled visits release their slots. */
    public Appointment book(int doctorId, int patientId, LocalDateTime start) {
        Doctor doctor = doctors.get(doctorId);
        Patient patient = patients.get(patientId);
        if (start == null || start.getSecond() != 0 || start.getNano() != 0)
            throw new InvalidDataException("Specify date and time to the minute.");
        for (Appointment a : visits.all()) {
            if (a.status() == Appointment.Status.CANCELLED) continue;
            if (a.doctor().id() != doctorId && a.patient().id() != patientId) continue;
            if (start.isBefore(a.start().plusMinutes(SLOT_MINUTES))
                    && a.start().isBefore(start.plusMinutes(SLOT_MINUTES)))
                throw new InvalidDataException("Schedule conflict with visit " + a.id());
        }
        return visits.add(id -> new Appointment(id, doctor, patient, start));
    }

    public Appointment get(int id) {
        return visits.find(id).orElseThrow(() -> new AppointmentNotFoundException(id));
    }

    public List<Appointment> schedule() {
        return visits.all().stream().sorted(Comparator.comparing(Appointment::start)).toList();
    }
}
