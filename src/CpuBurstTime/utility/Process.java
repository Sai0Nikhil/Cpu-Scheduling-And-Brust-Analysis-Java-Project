package CpuBurstTime.utility;

public class Process {

    private String pid;
    private int arrival;
    private int burst;

    public Process(String pid, int arrival, int burst) {
        this.pid = pid;
        this.arrival = arrival;
        this.burst = burst;
    }

    public String getPid() {
        return pid;
    }

    public int getArrival() {
        return arrival;
    }

    public int getBurst() {
        return burst;
    }

    @Override
    public String toString() {
        return "PID=" + pid + " | Arrival=" + arrival + " | Burst=" + burst;
    }
}
