package com.unbroke.utility;

public class Validation {

    public static boolean isEmpty(String text) {
        return text == null || text.trim().isEmpty();
    }

    public static boolean isValidAmount(double amount) {
        return amount > 0;
    }
}
