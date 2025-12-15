package CpuBurstTime.utility;

import java.util.*;

public class FCFSScheduler {

    public List<ProcessResult> runFCFS(List<Process> processes) {

        List<ProcessResult> results = new ArrayList<>();

        int currentTime = 0;

        for (Process p : processes) {
        	

            int startTime = Math.max(currentTime, p.getArrival());
            int completionTime = startTime + p.getBurst();

            int turnaroundTime = completionTime - p.getArrival();
            int waitingTime = turnaroundTime - p.getBurst();
            int responseTime = startTime - p.getArrival();  
            results.add(new ProcessResult(
                    p.getPid(),
                    p.getArrival(),
                    p.getBurst(),
                    completionTime,
                    turnaroundTime,
                    waitingTime,
                    responseTime  
            ));

            currentTime = completionTime;
        }
        ActivityLogger.logInfo("FCFS Scheduling executed");
        return results;
    }
}

