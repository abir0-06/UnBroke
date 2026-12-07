package com.unbroke.utility;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DateManager {

    public static String getCurrentDate() {
        return LocalDate.now().toString();
    }

    public static String getCurrentMonth() {

        return LocalDate.now().format(
                DateTimeFormatter.ofPattern("yyyy-MM")
        );
    }
}
