package com.airtribe.meditrack.interfaces;

import java.math.BigDecimal;

public interface Payable {
    BigDecimal balance();
    void pay();
}
