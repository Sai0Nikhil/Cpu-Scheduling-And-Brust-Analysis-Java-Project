package CpuBurstTime.utility;

public class AutoDecision {

    private String bestAlgorithm;
    private int bestRRQuantum;

    public AutoDecision(String bestAlgorithm, int bestRRQuantum) {
        this.bestAlgorithm = bestAlgorithm;
        this.bestRRQuantum = bestRRQuantum;
    }

    public String getBestAlgorithm() {
        return bestAlgorithm;
    }

    public int getBestRRQuantum() {
        return bestRRQuantum;
    }
}
