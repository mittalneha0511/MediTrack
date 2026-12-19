package com.airtribe.meditrack.service;

import com.airtribe.meditrack.entity.Patient;

public final class PatientService extends Directory<Patient> {
    public Patient register(String name, String phone) {
        return records.add(id -> new Patient(id, name, phone));
    }
}
