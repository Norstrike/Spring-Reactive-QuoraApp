package com.spring.QuoraApp.util;

import java.time.LocalDateTime;
import java.util.Objects;

public class CursorUtil {

    public static boolean isCursorValueParsable(String cursor) {
        if (Objects.isNull(cursor) || "".equals(cursor)) {
            return false;
        }
        try {
            LocalDateTime parse = LocalDateTime.parse(cursor);
            return true;
        } catch (Exception exception) {
            throw new RuntimeException("Cursor based value is not parseable");
        }
    }

    public static LocalDateTime ParseCursorValue(String cursor) {
        return LocalDateTime.parse(cursor);
    }
}
