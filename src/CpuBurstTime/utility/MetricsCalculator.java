package CpuBurstTime.utility;

import java.io.*;
import java.util.*;

public class MetricsCalculator {

    //  Append metrics AND return averages
    public static double[] writeMetricsCSV(List<ProcessResult> results, String algoName)
            throws IOException {

        double totalWT = 0, totalTAT = 0;

        File file = new File("metrics.csv");
        boolean append = file.exists() && file.length() > 0;

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file, true))) {

            //  Algorithm Heading
            bw.newLine();
            bw.write("========== " + algoName.toUpperCase() + " ==========");
            bw.newLine();

            // Header only on first file creation
            if (!append) {
                bw.write("pid,arrival,burst,completion,turnaround,waiting,response");
                bw.newLine();
            }

            for (ProcessResult r : results) {

                bw.write(r.pid + "," +
                         r.arrival + "," +
                         r.burst + "," +
                         r.completion + "," +
                         r.tat + "," +
                         r.wt + "," +
                         r.response);

                bw.newLine();

                totalWT += r.wt;
                totalTAT += r.tat;
            }

            double avgWT = totalWT / results.size();
            double avgTAT = totalTAT / results.size();

            bw.write("Average,,," + "," + avgTAT + "," + avgWT);
            bw.newLine();
            bw.newLine();

            return new double[]{avgTAT, avgWT};
        }
    }

    // CPU Utilization
    public static double calculateCPUUtilization(List<ProcessResult> results) {
        int totalBusyTime = 0;
        int lastCompletion = 0;

        for (ProcessResult r : results) {
            totalBusyTime += r.burst;
            lastCompletion = Math.max(lastCompletion, r.completion);
        }
        if (lastCompletion == 0) return 0;
        return ((double) totalBusyTime / lastCompletion) * 100;
    }

    // Throughput
    public static double calculateThroughput(List<ProcessResult> results) {
        int completed = results.size();
        int lastCompletion = 0;

        for (ProcessResult r : results) {
            lastCompletion = Math.max(lastCompletion, r.completion);
        }
        if (lastCompletion == 0) return 0;
        return (double) completed / lastCompletion;
    }
}
