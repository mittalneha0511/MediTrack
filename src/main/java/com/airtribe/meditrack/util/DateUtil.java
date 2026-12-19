package com.airtribe.meditrack.util;

import java.time.LocalDateTime;
import java.time.format.*;

public final class DateUtil {
    private DateUtil() {}
    public static final DateTimeFormatter FORMAT =
        DateTimeFormatter.ofPattern("uuuu-MM-dd HH:mm").withResolverStyle(ResolverStyle.STRICT);

    public static LocalDateTime parse(String input) {
        return LocalDateTime.parse(input.strip(), FORMAT);
    }
}
