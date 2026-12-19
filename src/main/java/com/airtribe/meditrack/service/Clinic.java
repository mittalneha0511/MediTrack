package com.airtribe.meditrack.service;

import java.io.*;
import java.nio.file.*;

/** Single-user snapshot. Load only trusted local files. */
public final class Clinic implements Serializable {
    public final DoctorService doctors = new DoctorService();
    public final PatientService patients = new PatientService();
    public final AppointmentService visits = new AppointmentService(doctors, patients);

    public void save(Path path) throws IOException {
        Path temp = Files.createTempFile(path.toAbsolutePath().getParent(), "clinic", ".tmp");
        try {
            try (var out = new ObjectOutputStream(Files.newOutputStream(temp))) {
                out.writeObject(this);
            }
            Files.move(temp, path, StandardCopyOption.REPLACE_EXISTING);
        } finally {
            Files.deleteIfExists(temp);
        }
    }

    public static Clinic load(Path path) throws IOException, ClassNotFoundException {
        if (Files.notExists(path)) return new Clinic();
        try (var in = new ObjectInputStream(Files.newInputStream(path))) {
            in.setObjectInputFilter(ObjectInputFilter.Config.createFilter(
                "maxdepth=32;maxrefs=1000000;com.airtribe.meditrack.**;java.base/*;!*"));
            if (in.readObject() instanceof Clinic clinic) return clinic;
            throw new IOException("Invalid clinic file");
        }
    }
}
