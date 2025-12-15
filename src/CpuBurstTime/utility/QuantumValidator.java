package CpuBurstTime.utility;

import CpuBurstTime.exception.InvalidQuantumException;

public class QuantumValidator {

    // Central place for Round Robin quantum validation
    public static void validateQuantum(int quantum)
            throws InvalidQuantumException {

        if (quantum <= 0) {
            throw new InvalidQuantumException(
                "Quantum Time Invalid ❌ Must be greater than 0");
        }

        if (quantum > 100) {   // safety upper bound
            throw new InvalidQuantumException(
                "Quantum Too Large ❌ Should be <= 100");
        }
    }
}
