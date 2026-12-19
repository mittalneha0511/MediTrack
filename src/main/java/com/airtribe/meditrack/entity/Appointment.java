package com.airtribe.meditrack.entity;

import java.io.Serializable;
import java.time.LocalDateTime;
import com.airtribe.meditrack.util.DateUtil;

public final class Appointment implements Serializable {
    public enum Status { BOOKED, CANCELLED, COMPLETED }
    private final int id;
    private final Doctor doctor;
    private final Patient patient;
    private final LocalDateTime start;
    private Status status = Status.BOOKED;
    private Bill bill;

    public Appointment(int id, Doctor doctor, Patient patient, LocalDateTime start) {
        this.id = id;
        this.doctor = doctor;
        this.patient = patient;
        this.start = start;
    }

    public int id() { return id; }
    public Doctor doctor() { return doctor; }
    public Patient patient() { return patient; }
    public LocalDateTime start() { return start; }
    public Status status() { return status; }

    private void requireBooked() {
        if (status != Status.BOOKED) throw new IllegalStateException("Visit already closed.");
    }

    public void cancel() {
        requireBooked();
        status = Status.CANCELLED;
    }

    public void complete() {
        requireBooked();
        bill = new Bill(id, doctor.fee());
        status = Status.COMPLETED;
    }

    public Bill bill() {
        if (bill == null) throw new IllegalStateException("Only completed visits have bills.");
        return bill;
    }

    @Override public String toString() {
        return id + " | " + DateUtil.FORMAT.format(start) + " | " + doctor.name()
            + " / " + patient.name() + " | " + status + (bill == null ? "" : " | " + bill.summary());
    }
}
