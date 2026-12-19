package com.airtribe.meditrack;

import java.io.*;
import java.math.BigDecimal;
import java.nio.file.Path;
import java.time.DateTimeException;
import java.util.*;
import com.airtribe.meditrack.constants.Constants;
import com.airtribe.meditrack.exception.AppointmentNotFoundException;
import com.airtribe.meditrack.service.Clinic;
import com.airtribe.meditrack.util.*;

public final class Main {
    private static final Scanner INPUT = new Scanner(System.in);
    private static final Path FILE = Path.of(Constants.FILE);

    private static String ask(String label) {
        System.out.print(label + "> ");
        return INPUT.nextLine().strip();
    }

    private static int id(String type) { return Integer.parseInt(ask(type + " ID")); }

    private static void show(List<?> rows) {
        if (rows.isEmpty()) System.out.println("No records found.");
        rows.forEach(System.out::println);
    }

    public static void main(String[] args) throws Exception {
        Clinic clinic = Clinic.load(FILE);
        var visits = clinic.visits;
        System.out.println("MediTrack  |  Clinic desk  |  INR");
        while (true) {
            System.out.println("""
                1 Add doctor    2 Add patient    3 Find doctors   4 Find patients
                5 Book visit    6 Schedule       7 Cancel         8 Complete
                9 Pay bill     10 Export CSV     0 Exit""");
            try {
                switch (ask("Choice")) {
                    case "0" -> { return; }
                    case "1" -> System.out.println(clinic.doctors.register(ask("Doctor name"),
                        ask("Specialty"), new BigDecimal(ask("Fee"))));
                    case "2" -> System.out.println(clinic.patients.register(ask("Patient name"), ask("Phone")));
                    case "3" -> show(clinic.doctors.search(ask("Search or Enter for all")));
                    case "4" -> show(clinic.patients.search(ask("Search or Enter for all")));
                    case "5" -> System.out.println(visits.book(id("Doctor"), id("Patient"),
                        DateUtil.parse(ask("Start YYYY-MM-DD HH:mm"))));
                    case "6" -> show(visits.schedule());
                    case "7" -> visits.get(id("Visit")).cancel();
                    case "8" -> {
                        var visit = visits.get(id("Visit"));
                        visit.complete();
                        System.out.println(visit.bill().summary());
                    }
                    case "9" -> {
                        var bill = visits.get(id("Visit")).bill();
                        bill.pay();
                        System.out.println(bill.summary());
                    }
                    case "10" -> {
                        CSVUtil.export(Path.of("appointments.csv"), visits.schedule());
                        System.out.println("Wrote appointments.csv");
                    }
                    default -> { System.out.println("Choose 0 through 10."); continue; }
                }
            } catch (NoSuchElementException end) {
                return;
            } catch (NumberFormatException error) {
                System.out.println("Invalid number.");
                continue;
            } catch (IllegalArgumentException | IllegalStateException | DateTimeException
                     | AppointmentNotFoundException | IOException error) {
                System.out.println(error.getMessage());
                continue;
            }
            clinic.save(FILE);
        }
    }
}
