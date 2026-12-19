package com.airtribe.meditrack.util;

import java.io.Serializable;

public final class IdGenerator implements Serializable {
    private int last;
    public int next() { return ++last; }
}
