package CpuBurstTime.utility;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ActivityLogger {

    private static final String LOG_FILE = "activity.log";

    private static String getTimeStamp() {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        return dtf.format(LocalDateTime.now());
    }

    public static void logInfo(String message) {
        log("INFO", message);
    }

    public static void logError(String message) {
        log("ERROR", message);
    }

    private static void log(String type, String message) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(LOG_FILE, true))) {
            bw.write("[" + getTimeStamp() + "] [" + type + "] " + message);
            bw.newLine();
        } catch (IOException e) {
            System.out.println(" Logging Failed: " + e.getMessage());
        }
    }
}
