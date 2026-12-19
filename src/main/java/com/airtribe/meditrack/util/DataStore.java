package com.airtribe.meditrack.util;

import java.io.Serializable;
import java.util.*;
import java.util.function.IntFunction;

/** Preserves insertion order and saves its ID sequence with the records. */
public final class DataStore<T extends Serializable> implements Serializable {
    private final Map<Integer,T> rows = new LinkedHashMap<>();
    private final IdGenerator ids = new IdGenerator();

    public T add(IntFunction<T> factory) {
        int id = ids.next();
        T row = factory.apply(id);
        rows.put(id, row);
        return row;
    }

    public Optional<T> find(int id) { return Optional.ofNullable(rows.get(id)); }
    public List<T> all() { return List.copyOf(rows.values()); }
}
