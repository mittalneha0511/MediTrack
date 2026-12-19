package com.airtribe.meditrack.entity;

import java.math.BigDecimal;
import com.airtribe.meditrack.util.Validator;

public final class Doctor extends Person {
    private final String specialty;
    private final BigDecimal fee;

    public Doctor(int id, String name, String specialty, BigDecimal fee) {
        super(id, name);
        this.specialty = Validator.required(specialty);
        this.fee = Validator.fee(fee);
    }

    public BigDecimal fee() { return fee; }
    @Override public String details() { return specialty + " | INR " + fee; }
}
