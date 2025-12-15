package CpuBurstTime.main;

import CpuBurstTime.utility.*;
import CpuBurstTime.utility.Process;
import CpuBurstTime.exception.*;

import java.io.IOException;
import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        ProcessLoader loader = new ProcessLoader();
        FCFSScheduler fcfs = new FCFSScheduler();
        RoundRobinScheduler rr = new RoundRobinScheduler();
        SJFScheduler sjf = new SJFScheduler();
        SRTFScheduler srtf = new SRTFScheduler();

        List<Process> processes = new ArrayList<>();
        List<ProcessResult> results;

        int quantum = 0;
        boolean loaded = false;

        //  Program Start Log
        ActivityLogger.logInfo("Program started");

        for (;;) {

            System.out.println("\n Welcome To CPU Scheduling Simulator ");

            //  BEFORE LOAD MENU 
            if (!loaded) {

                System.out.println("1. Load Processes from input.csv");
                System.out.println("2. Display Processes (if any)");
                System.out.println("3. Exit");
                System.out.print("Enter your choice: ");

                int choice = s.nextInt();

                try {
                    switch (choice) {

                        case 1:
                            processes = loader.loadProcesses("input.csv");
                            loaded = true;
                            System.out.println(" Processes loaded successfully!Thank you");
                            ActivityLogger.logInfo("Processes loaded from input.csv");
                            break;

                        case 2:
                            if (processes.isEmpty()) {
                                System.out.println(" No processes loaded yet!");
                            } else {
                                System.out.println("\n--- Loaded Processes ---");
                                for (Process p : processes) {
                                    System.out.println(p);
                                }
                            }
                            break;

                        case 3:
                            ActivityLogger.logInfo("Program terminated by user");
                            System.out.println(" Exiting Program...");
                            System.exit(0);

                        default:
                            System.out.println(" Invalid Option!");
                    }
                } catch (NegativeBurstException | OverlappingArrivalException e) {
                    System.out.println("ERROR: " + e.getMessage());
                    ActivityLogger.logError(e.getMessage());
                } catch (Exception e) {
                    System.out.println("Unknown Error: " + e.getMessage());
                    ActivityLogger.logError(e.getMessage());
                }

            }
            //  AFTER LOAD MENU 
            else {

                System.out.println("1. Run FCFS → Fisrt come first serve");
                System.out.println("2. Run RR   → Round Robin");
                System.out.println("3. Run SJF  → Shortest job first");
                System.out.println("4. Run SRTF → Shortest Remaining Time First");
                System.out.println("5. Auto Select Best Algorithm & Run");
                System.out.println("6. Display Loaded Processes");
                System.out.println("7. Exit");
                System.out.print(" Please Enter your choice ");

                int choice = s.nextInt();

                try {
                    switch (choice) {

                        // FCFS 
                        case 1:
                            results = fcfs.runFCFS(processes);
                            GanttWriter.writeGantt(results, "FCFS");

                            double[] avgsFCFS = MetricsCalculator.writeMetricsCSV(results, "FCFS");
                            double cpuFCFS = MetricsCalculator.calculateCPUUtilization(results);
                            double throughputFCFS = MetricsCalculator.calculateThroughput(results);

                            System.out.println("FCFS Executed");
                            System.out.println("Average Turnaround Time = " + avgsFCFS[0]);
                            System.out.println("Average Waiting Time    = " + avgsFCFS[1]);
                            System.out.println("CPU Utilization         = " + cpuFCFS + "%");
                            System.out.println("Throughput              = " + throughputFCFS);

                            ActivityLogger.logInfo("FCFS Scheduling executed");
                            break;

                        // ROUND ROBIN 
                        case 2:
                            System.out.print("Enter Round Robin Quantum: ");
                            quantum = s.nextInt();
                            QuantumValidator.validateQuantum(quantum);

                            results = rr.runRoundRobin(processes, quantum);
                            GanttWriter.writeGantt(results, "RR(Q=" + quantum + ")");

                            double[] avgsRR = MetricsCalculator.writeMetricsCSV(results, "RR(Q=" + quantum + ")");
                            double cpuRR = MetricsCalculator.calculateCPUUtilization(results);
                            double throughputRR = MetricsCalculator.calculateThroughput(results);

                            System.out.println("Round Robin Executed");
                            System.out.println("Average Turnaround Time = " + avgsRR[0]);
                            System.out.println("Average Waiting Time    = " + avgsRR[1]);
                            System.out.println("CPU Utilization         = " + cpuRR + "%");
                            System.out.println("Throughput              = " + throughputRR);

                            ActivityLogger.logInfo("Round Robin executed with quantum = " + quantum);
                            break;

                        // ========== SJF ==========
                        case 3:
                            results = sjf.runSJF(processes);
                            GanttWriter.writeGantt(results, "SJF");

                            double[] avgsSJF = MetricsCalculator.writeMetricsCSV(results, "SJF");
                            double cpuSJF = MetricsCalculator.calculateCPUUtilization(results);
                            double throughputSJF = MetricsCalculator.calculateThroughput(results);

                            System.out.println("SJF Executed");
                            System.out.println("Average Turnaround Time = " + avgsSJF[0]);
                            System.out.println("Average Waiting Time    = " + avgsSJF[1]);
                            System.out.println("CPU Utilization         = " + cpuSJF + "%");
                            System.out.println("Throughput              = " + throughputSJF);

                            ActivityLogger.logInfo("SJF Scheduling executed");
                            break;

                        // ========== SRTF ==========
                        case 4:
                            results = srtf.runSRTF(processes);
                            GanttWriter.writeGantt(results, "SRTF");

                            double[] avgsSRTF = MetricsCalculator.writeMetricsCSV(results, "SRTF");
                            double cpuSRTF = MetricsCalculator.calculateCPUUtilization(results);
                            double throughputSRTF = MetricsCalculator.calculateThroughput(results);

                            System.out.println("SRTF Executed");
                            System.out.println("Average Turnaround Time = " + avgsSRTF[0]);
                            System.out.println("Average Waiting Time    = " + avgsSRTF[1]);
                            System.out.println("CPU Utilization         = " + cpuSRTF + "%");
                            System.out.println("Throughput              = " + throughputSRTF);

                            ActivityLogger.logInfo("SRTF Scheduling executed");
                            break;

                        // ==========  AUTO MODE ==========
                        case 5:

                            AutoDecision decision = BestAlgorithmSelector.selectBestAlgorithm(
                                    processes, fcfs, rr, sjf, srtf
                            );

                            String best = decision.getBestAlgorithm();
                            int bestQ = decision.getBestRRQuantum();

                            System.out.println("\n AUTO MODE ACTIVATED");
                            System.out.println(" Best Algorithm = " + best);

                            ActivityLogger.logInfo("AUTO MODE selected best algorithm = " + best);

                            double[] avgsAUTO;

                            if ("FCFS".equals(best)) {
                                results = fcfs.runFCFS(processes);
                                GanttWriter.writeGantt(results, "AUTO-FCFS");
                                avgsAUTO = MetricsCalculator.writeMetricsCSV(results, "AUTO-FCFS");

                            } else if ("RR".equals(best)) {
                                results = rr.runRoundRobin(processes, bestQ);
                                GanttWriter.writeGantt(results, "AUTO-RR(Q=" + bestQ + ")");
                                avgsAUTO = MetricsCalculator.writeMetricsCSV(results, "AUTO-RR(Q=" + bestQ + ")");

                            } else if ("SJF".equals(best)) {
                                results = sjf.runSJF(processes);
                                GanttWriter.writeGantt(results, "AUTO-SJF");
                                avgsAUTO = MetricsCalculator.writeMetricsCSV(results, "AUTO-SJF");

                            } else {
                                results = srtf.runSRTF(processes);
                                GanttWriter.writeGantt(results, "AUTO-SRTF");
                                avgsAUTO = MetricsCalculator.writeMetricsCSV(results, "AUTO-SRTF");
                            }

                            double cpuAUTO = MetricsCalculator.calculateCPUUtilization(results);
                            double throughputAUTO = MetricsCalculator.calculateThroughput(results);

                            System.out.println("AUTO MODE EXECUTED");
                            System.out.println("Average Turnaround Time = " + avgsAUTO[0]);
                            System.out.println("Average Waiting Time    = " + avgsAUTO[1]);
                            System.out.println("CPU Utilization         = " + cpuAUTO + "%");
                            System.out.println("Throughput              = " + throughputAUTO);

                            break;

                        // ========== DISPLAY ==========
                        case 6:
                            for (Process p : processes) System.out.println(p);
                            break;

                        // ========== EXIT ==========
                        case 7:
                            ActivityLogger.logInfo("Program terminated by user");
                            System.out.println("Bye!");
                            System.exit(0);

                        default:
                            System.out.println(" Invalid Option!");
                    }

                } catch (InvalidQuantumException | IOException e) {
                    System.out.println("ERROR: " + e.getMessage());
                    ActivityLogger.logError(e.getMessage());
                } catch (Exception e) {
                    System.out.println("Unknown Error: " + e.getMessage());
                    ActivityLogger.logError(e.getMessage());
              
                }
            
            }
          
        }
    }
}

