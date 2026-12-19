package com.airtribe.meditrack.service;

import com.airtribe.meditrack.entity.Doctor;
import java.math.BigDecimal;

public final class DoctorService extends Directory<Doctor> {
    public Doctor register(String name, String specialty, BigDecimal fee) {
        return records.add(id -> new Doctor(id, name, specialty, fee));
    }
}
