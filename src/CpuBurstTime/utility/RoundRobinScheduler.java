package CpuBurstTime.utility;

import java.util.*;

public class RoundRobinScheduler {

    public List<ProcessResult> runRoundRobin(List<Process> processes, int quantum) {

        List<ProcessResult> results = new ArrayList<>();

        Map<String, Integer> remainingBurst = new HashMap<>();
        Map<String, Integer> arrivalMap = new HashMap<>();

        //  Track FIRST execution time for Response Time
        Map<String, Integer> firstStart = new HashMap<>();

        Queue<Process> readyQueue = new LinkedList<>();

        // Initialize maps
        for (Process p : processes) {
            remainingBurst.put(p.getPid(), p.getBurst());
            arrivalMap.put(p.getPid(), p.getArrival());
        }

        int currentTime = 0;
        int completed = 0;
        int n = processes.size();

        // Sort processes by arrival time
        processes.sort(Comparator.comparingInt(Process::getArrival));

        int index = 0;

        while (completed < n) {

            //  Add arrived processes to queue
            while (index < n && processes.get(index).getArrival() <= currentTime) {
                readyQueue.add(processes.get(index));
                index++;
            }

            if (readyQueue.isEmpty()) {
                currentTime++;
                continue;
            }

            Process current = readyQueue.poll();
            String pid = current.getPid();

            //  STORE FIRST EXECUTION TIME (RT)
            if (!firstStart.containsKey(pid)) {
                firstStart.put(pid, currentTime);
            }

            int remBurst = remainingBurst.get(pid);

            int execTime = Math.min(quantum, remBurst);
            currentTime += execTime;

            remBurst -= execTime;
            remainingBurst.put(pid, remBurst);

            // Add newly arrived processes during execution
            while (index < n && processes.get(index).getArrival() <= currentTime) {
                readyQueue.add(processes.get(index));
                index++;
            }

            // If process finished
            if (remBurst == 0) {

                int completionTime = currentTime;
                int tat = completionTime - arrivalMap.get(pid);
                int wt = tat - current.getBurst();

                //  RESPONSE TIME
                int responseTime = firstStart.get(pid) - arrivalMap.get(pid);

                //  PASS RT TO ProcessResult
                results.add(new ProcessResult(
                        pid,
                        arrivalMap.get(pid),
                        current.getBurst(),
                        completionTime,
                        tat,
                        wt,
                        responseTime
                ));

                completed++;

            } else {
                  //Put back into queue
                readyQueue.add(current);
            }
        }

        ActivityLogger.logInfo("Round Robin executed with Quantum = " + quantum);

        return results;
    }
}
