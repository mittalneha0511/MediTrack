package com.airtribe.meditrack.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import com.airtribe.meditrack.interfaces.Payable;
import com.airtribe.meditrack.util.Validator;

public final class Bill implements Payable, Serializable {
    private final int appointmentId;
    private final BigDecimal total;
    private boolean paid;

    Bill(int appointmentId, BigDecimal fee) {
        this.appointmentId = appointmentId;
        total = Validator.fee(fee);
        paid = total.signum() == 0;
    }

    public BigDecimal balance() { return paid ? BigDecimal.ZERO.setScale(2) : total; }

    public void pay() {
        if (paid) throw new IllegalStateException("Already paid.");
        paid = true;
    }

    public BillSummary summary() { return new BillSummary(appointmentId, total, balance(), paid); }
}
