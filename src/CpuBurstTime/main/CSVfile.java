package CpuBurstTime.main;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;

public class CSVfile {

    public static void main(String[] args) {

        String inputFile = "input.csv";
        String outputFile = "output.csv";

        //  READ CSV
        System.out.println("Reading data from CSV:");

        try (BufferedReader br = new BufferedReader(new FileReader(inputFile))) {

            String line;
            br.readLine(); // skip header

            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                System.out.println(Arrays.toString(values));
            }

        } catch (Exception e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        // APPEND CSV
        System.out.println("Appending data to CSV:");

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(outputFile, true))) {

            bw.write("PID,Arrival,Burst");
            bw.newLine();
            bw.write("P1,0,8");
            bw.newLine();
            bw.write("P2,1,4");
            bw.newLine();
            bw.write("P3,2,9");
            bw.newLine();
            bw.write("P4,3,5");
            bw.newLine();

            System.out.println("Data appended to output.csv successfully.");

        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
}
