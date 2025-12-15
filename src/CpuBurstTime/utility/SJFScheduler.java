package CpuBurstTime.utility;

import java.util.*;

public class SJFScheduler {

    public List<ProcessResult> runSJF(List<Process> processes) {

        List<ProcessResult> results = new ArrayList<>();

        //  Sort processes by arrival time
        List<Process> sorted = new ArrayList<>(processes);
        sorted.sort(Comparator.comparingInt(Process::getArrival));

        //  PriorityQueue: shortest burst first, then earliest arrival
        PriorityQueue<Process> readyQueue = new PriorityQueue<>(
                Comparator.comparingInt(Process::getBurst)
                          .thenComparingInt(Process::getArrival)
        );

        int currentTime = 0;
        int index = 0;
        int n = sorted.size();

        while (index < n || !readyQueue.isEmpty()) {

            //  Add all processes that have arrived by currentTime
            while (index < n && sorted.get(index).getArrival() <= currentTime) {
                readyQueue.add(sorted.get(index));
                index++;
            }

            //  If no process is ready, jump time to next arrival
            if (readyQueue.isEmpty()) {
                if (index < n) {
                    currentTime = sorted.get(index).getArrival();
                    continue;
                } else {
                    break;
                }
            }

            //  Pick shortest job
            Process selected = readyQueue.poll();

            int start = currentTime;
            int completion = start + selected.getBurst();
            int tat = completion - selected.getArrival();
            int wt = tat - selected.getBurst();

            //  Response Time (RT) = first start - arrival
            int responseTime = start - selected.getArrival();

            results.add(new ProcessResult(
                    selected.getPid(),
                    selected.getArrival(),
                    selected.getBurst(),
                    completion,
                    tat,
                    wt,
                    responseTime
            ));

            currentTime = completion;
        }

        ActivityLogger.logInfo("SJF Scheduling executed (PriorityQueue based)");

        return results;
    }
}
