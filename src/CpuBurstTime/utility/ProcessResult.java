package CpuBurstTime.utility;

public class ProcessResult {

    public String pid;
    public int arrival;
    public int burst;
    public int completion;
    public int tat;
    public int wt;
    public int response;   

    public ProcessResult(String pid, int arrival, int burst,
                         int completion, int tat, int wt, int response) {

        this.pid = pid;
        this.arrival = arrival;
        this.burst = burst;
        this.completion = completion;
        this.tat = tat;
        this.wt = wt;
        this.response = response;
    }
}
