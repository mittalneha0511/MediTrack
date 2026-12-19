package com.airtribe.meditrack.entity;

import java.math.BigDecimal;

/** Immutable receipt snapshot. */
public record BillSummary(int appointmentId, BigDecimal total, BigDecimal balance, boolean paid) {}
