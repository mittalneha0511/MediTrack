package com.airtribe.meditrack.util;

import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import com.airtribe.meditrack.entity.Appointment;

public final class CSVUtil {
    private CSVUtil() {}

    public static void export(Path path, List<Appointment> visits) throws IOException {
        try (var out = Files.newBufferedWriter(path)) {
            out.write("visit,start,doctor_id,patient_id,status,fee_inr,balance_inr\n");
            for (var a : visits) {
                String amounts = a.status() == Appointment.Status.COMPLETED
                    ? a.bill().summary().total() + "," + a.bill().balance() : ",";
                out.write(a.id() + "," + DateUtil.FORMAT.format(a.start()) + "," + a.doctor().id()
                    + "," + a.patient().id() + "," + a.status() + "," + amounts + "\n");
            }
        }
    }
}
