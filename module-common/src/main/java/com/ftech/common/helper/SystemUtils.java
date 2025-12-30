package com.ftech.common.helper;

import java.text.Normalizer;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class SystemUtils {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static boolean isNullOrEmpty(String input) {
        return input == null || input.isEmpty();
    }

    public static boolean isNotNullOrEmpty(String input) {
        return input != null && !input.isEmpty();
    }

    public static LocalDateTime getCurrentDateTime() {
        return LocalDateTime.now();
    }
    public static String escapeAndRemoveAccentsSqlLike(String keyword) {
        if (keyword == null) return null;
        return removeAccents(keyword).toLowerCase()
            .replace("\\", "\\\\")
            .replace("_", "\\_")
            .replace("%", "\\%");
    }

    public static String removeAccents(String keyword) {
        if (keyword == null) return null;
        String normalized = Normalizer.normalize(keyword, Normalizer.Form.NFD);

        String noAccents = normalized.replaceAll("\\p{M}", "");

        noAccents = noAccents.replace("đ", "d").replace("Đ", "D");
        return  noAccents;

    }

//    public static String getCurrentUsername() {
////        try {
////
////
////        }
////        catch () {
////
////        }
//    }
}
