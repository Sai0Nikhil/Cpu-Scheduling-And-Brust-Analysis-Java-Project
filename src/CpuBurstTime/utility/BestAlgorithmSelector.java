package CpuBurstTime.utility;

import java.util.*;

public class BestAlgorithmSelector {

    public static AutoDecision selectBestAlgorithm(
            List<Process> processes,
            FCFSScheduler fcfs,
            RoundRobinScheduler rr,
            SJFScheduler sjf,
            SRTFScheduler srtf) {

        try {

            //  Run all algorithms once
            List<ProcessResult> fcfsRes = fcfs.runFCFS(processes);
            List<ProcessResult> sjfRes  = sjf.runSJF(processes);
            List<ProcessResult> srtfRes = srtf.runSRTF(processes);

            int bestQuantum = 4;
            List<ProcessResult> rrRes = rr.runRoundRobin(processes, bestQuantum);

            //  Get metrics
            double[] fcfsAvg = MetricsCalculator.writeMetricsCSV(fcfsRes, "AUTO-FCFS-ANALYSIS");
            double[] sjfAvg  = MetricsCalculator.writeMetricsCSV(sjfRes,  "AUTO-SJF-ANALYSIS");
            double[] srtfAvg = MetricsCalculator.writeMetricsCSV(srtfRes, "AUTO-SRTF-ANALYSIS");
            double[] rrAvg   = MetricsCalculator.writeMetricsCSV(rrRes,   "AUTO-RR-ANALYSIS");

            double fcfsScore = fcfsAvg[1]; // Waiting Time
            double sjfScore  = sjfAvg[1];
            double srtfScore = srtfAvg[1];
            double rrScore   = rrAvg[1];

            //  Pick smallest waiting time
            double min = Math.min(Math.min(fcfsScore, sjfScore),
                                   Math.min(srtfScore, rrScore));

            if (min == fcfsScore)
                return new AutoDecision("FCFS", 0);

            else if (min == sjfScore)
                return new AutoDecision("SJF", 0);

            else if (min == srtfScore)
                return new AutoDecision("SRTF", 0);

            else
                return new AutoDecision("RR", bestQuantum);

        } catch (Exception e) {
            return new AutoDecision("FCFS", 0); // Safe fallback
        }
    }
}
