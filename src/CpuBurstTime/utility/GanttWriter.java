package CpuBurstTime.utility;

import java.io.*;
import java.util.*;

public class GanttWriter {

    public static void writeGantt(List<ProcessResult> results, String algoName)
            throws IOException {

        File file = new File("gantt.txt");

        // APPEND MODE = true
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file, true))) {

            //  ALGORITHM HEADING (MERGED STYLE)
            bw.newLine();
            bw.write("========================================");
            bw.newLine();
            bw.write("GANTT CHART - " + algoName);
            bw.newLine();
            bw.write("========================================");
            bw.newLine();

            //  Process blocks
            for (ProcessResult r : results) {
                bw.write("| " + r.pid + " ");
            }
            bw.write("|");
            bw.newLine();

            //  Time line
            bw.write("0");
            for (ProcessResult r : results) {
                bw.write("    " + r.completion);
            }
            bw.newLine();

            bw.write("----------------------------------------");
            bw.newLine();
            bw.newLine();
        }
    }
}
