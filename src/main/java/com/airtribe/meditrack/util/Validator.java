package com.airtribe.meditrack.util;

import com.airtribe.meditrack.exception.InvalidDataException;
import java.math.BigDecimal;

public final class Validator {
    private Validator() {}

    public static String required(String value) {
        if (value == null || value.isBlank()) throw new InvalidDataException("Enter a value.");
        return value.strip();
    }

    public static BigDecimal fee(BigDecimal amount) {
        if (amount == null || amount.signum() < 0 || amount.stripTrailingZeros().scale() > 2)
            throw new InvalidDataException("Enter a nonnegative fee with up to two decimal places.");
        return amount.setScale(2);
    }
}
