package bank.util;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class EventLogger {
    private static final DateTimeFormatter TIME_FMT = DateTimeFormatter.ofPattern("HH:mm:ss");
    private static int stepMinutes = 0;

    public static void log(String source, String message) {
        String time = LocalTime.of(9, 0).plusMinutes(stepMinutes++).format(TIME_FMT);
        System.out.printf("[%s] [%s] %s%n", time, source, message);
    }

    public static void resetTime() {
        stepMinutes = 0;
    }
}