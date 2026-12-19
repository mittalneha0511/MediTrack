package com.airtribe.meditrack.test;

import java.math.BigDecimal;
import java.nio.file.*;
import java.time.format.DateTimeParseException;
import com.airtribe.meditrack.exception.*;
import com.airtribe.meditrack.service.Clinic;
import com.airtribe.meditrack.util.*;

/** Run directly without JUnit or assertion flags. */
public class TestRunner {
    private static int passed;

    private static void check(boolean result, String label) {
        if (!result) throw new AssertionError(label);
        passed++;
        System.out.println("PASS " + label);
    }

    private static void rejects(Class<? extends RuntimeException> type, Runnable action, String label) {
        try {
            action.run();
        } catch (RuntimeException error) {
            if (!type.isInstance(error)) throw error;
            check(true, label);
            return;
        }
        throw new AssertionError(label);
    }

    public static void main(String[] args) throws Exception {
        var c = new Clinic();
        var v = c.visits;
        var time = DateUtil.parse("2030-05-01 10:00");
        c.doctors.register("Asha", "ENT", new BigDecimal("500"));
        c.doctors.register("Dev", "General", BigDecimal.ZERO);
        c.patients.register("Ravi", "9876543210");
        c.patients.register("Maya", "9876543211");
        check(c.doctors.search("ent").size() == 1, "specialty search");
        check(c.patients.search("RAV").size() == 1, "patient search");
        rejects(InvalidDataException.class, () -> c.patients.register("A", "abc"), "phone");
        rejects(InvalidDataException.class, () -> Validator.fee(new BigDecimal("-1")), "fee");
        rejects(DateTimeParseException.class, () -> DateUtil.parse("2030-02-30 10:00"), "date");
        rejects(AppointmentNotFoundException.class, () -> v.get(50), "unknown visit");
        rejects(InvalidDataException.class, () -> v.book(1, 8, time), "unknown patient");
        var a = v.book(1, 1, time);
        rejects(InvalidDataException.class, () -> v.book(1, 2, time.plusMinutes(29)), "doctor overlap");
        rejects(InvalidDataException.class, () -> v.book(2, 1, time.minusMinutes(1)), "patient overlap");
        rejects(IllegalStateException.class, a::bill, "early billing");
        a.cancel();
        rejects(IllegalStateException.class, a::complete, "cancelled visit");
        var b = v.book(1, 1, time);
        b.complete();
        var before = b.bill().summary();
        b.bill().pay();
        check(!before.paid() && b.bill().balance().signum() == 0, "immutable snapshot and payment");
        rejects(IllegalStateException.class, b.bill()::pay, "duplicate payment");
        var next = v.book(2, 1, time.plusMinutes(30));
        next.complete();
        check(next.bill().summary().paid(), "adjacent free visit");
        Path file = Files.createTempFile("meditrack", ".ser");
        try {
            c.save(file);
            var restored = Clinic.load(file);
            check(restored.visits.get(2).bill().summary().paid(), "restore payment");
            check(restored.visits.book(1, 1, time.plusDays(1)).id() == 4, "restore sequence");
            CSVUtil.export(file, v.schedule());
            check(Files.readAllLines(file).get(2).endsWith("COMPLETED,500.00,0.00"), "CSV");
        } finally {
            Files.deleteIfExists(file);
        }
        System.out.println(passed + " checks passed");
    }
}
