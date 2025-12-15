package CpuBurstTime.utility;

import CpuBurstTime.exception.NegativeBurstException;
import CpuBurstTime.exception.OverlappingArrivalException;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.*;

public class ProcessLoader {

    public List<Process> loadProcesses(String filePath)
            throws NegativeBurstException, OverlappingArrivalException {

        List<Process> processList = new ArrayList<>();
        Set<Integer> arrivalSet = new HashSet<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {

            String line = br.readLine(); 

            while ((line = br.readLine()) != null) {

                String[] parts = line.split(",");

                String pid = parts[0];
                int arrival = Integer.parseInt(parts[1]);
                int burst = Integer.parseInt(parts[2]);

                // VALIDATION 1: Burst must be positive
                if (burst <= 0) {
                    throw new NegativeBurstException(
                            "Invalid Burst Time for process " + pid);
                }

                // VALIDATION 2: Arrival must not overlap
                if (arrivalSet.contains(arrival)) {
                    throw new OverlappingArrivalException(
                            "Overlapping Arrival Time Found: " + arrival);
                }

                arrivalSet.add(arrival);

                // Create Process Object
                Process p = new Process(pid, arrival, burst);
                processList.add(p);
            }
        }
        catch (Exception e) {
            System.out.println("File Error: " + e.getMessage());
        }

        return processList;
    }
}
