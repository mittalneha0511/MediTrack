package com.airtribe.meditrack.entity;

import java.io.Serializable;
import com.airtribe.meditrack.util.Validator;

public abstract class Person implements Serializable {
    private final int id;
    private final String name;

    protected Person(int id, String name) {
        this.id = id;
        this.name = Validator.required(name);
    }

    public final int id() { return id; }
    public final String name() { return name; }
    public abstract String details();

    @Override public String toString() { return id + " | " + name + " | " + details(); }
}
