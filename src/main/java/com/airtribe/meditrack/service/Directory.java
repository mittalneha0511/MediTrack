package com.airtribe.meditrack.service;

import java.io.Serializable;
import java.util.*;
import com.airtribe.meditrack.entity.Person;
import com.airtribe.meditrack.interfaces.Searchable;
import com.airtribe.meditrack.util.DataStore;
import com.airtribe.meditrack.exception.InvalidDataException;

public abstract class Directory<T extends Person> implements Searchable<T>, Serializable {
    protected final DataStore<T> records = new DataStore<>();

    public T get(int id) {
        return records.find(id).orElseThrow(() -> new InvalidDataException("Unknown person ID " + id));
    }

    public List<T> search(String query) {
        String key = query.strip().toLowerCase(Locale.ROOT);
        return records.all().stream()
            .filter(p -> p.toString().toLowerCase(Locale.ROOT).contains(key)).toList();
    }
}
