package CpuBurstTime.utility;

import java.util.*;

public class SRTFScheduler {

    public List<ProcessResult> runSRTF(List<Process> processes) {

        List<ProcessResult> results = new ArrayList<>();

        //  Sort by arrival time
        List<Process> sorted = new ArrayList<>(processes);
        sorted.sort(Comparator.comparingInt(Process::getArrival));

        //  Remaining burst for each process
        Map<String, Integer> remaining = new HashMap<>();
        //  First response time tracker
        Map<String, Integer> firstResponse = new HashMap<>();

        for (Process p : sorted) {
            remaining.put(p.getPid(), p.getBurst());
            firstResponse.put(p.getPid(), -1); // not yet responded
        }

        //  PriorityQueue: shortest remaining time first
        PriorityQueue<Process> readyQueue = new PriorityQueue<>(
                Comparator.comparingInt(p -> remaining.get(p.getPid()))
        );

        int currentTime = 0;
        int index = 0;
        int completed = 0;
        int n = sorted.size();

        while (completed < n) {

            // Add newly arrived processes
            while (index < n && sorted.get(index).getArrival() <= currentTime) {
                readyQueue.add(sorted.get(index));
                index++;
            }

            //  If no process ready, jump time
            if (readyQueue.isEmpty()) {
                if (index < n) {
                    currentTime = sorted.get(index).getArrival();
                    continue;
                }
            } else {

                Process current = readyQueue.poll();
                String pid = current.getPid();

                //  FIRST CPU RESPONSE (RT)
                if (firstResponse.get(pid) == -1) {
                    firstResponse.put(pid, currentTime - current.getArrival());
                }

                // Execute 1 unit of time
                remaining.put(pid, remaining.get(pid) - 1);
                currentTime++;

                //  Add new arrivals during this 1 unit execution
                while (index < n && sorted.get(index).getArrival() <= currentTime) {
                    readyQueue.add(sorted.get(index));
                    index++;
                }

                //  If finished
                if (remaining.get(pid) == 0) {
                    int completion = currentTime;
                    int tat = completion - current.getArrival();
                    int wt = tat - current.getBurst();
                    int rt = firstResponse.get(pid);

                    results.add(new ProcessResult(
                            pid,
                            current.getArrival(),
                            current.getBurst(),
                            completion,
                            tat,
                            wt,
                            rt
                    ));

                    completed++;
                } else {
                    //  Still remaining → reinsert
                    readyQueue.add(current);
                }
            }
        }

        ActivityLogger.logInfo("SRTF Scheduling executed (PriorityQueue + Preemption)");

        return results;
    }
}
