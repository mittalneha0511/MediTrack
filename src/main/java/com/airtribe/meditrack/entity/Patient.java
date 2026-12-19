package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.util.Validator;
import com.airtribe.meditrack.exception.InvalidDataException;

public final class Patient extends Person {
    private final String phone;

    public Patient(int id, String name, String phone) {
        super(id, name);
        this.phone = Validator.required(phone);
        if (!this.phone.matches("[+]?[0-9]{7,15}"))
            throw new InvalidDataException("Enter 7 to 15 phone digits with an optional leading +.");
    }

    @Override public String details() { return phone; }
}
