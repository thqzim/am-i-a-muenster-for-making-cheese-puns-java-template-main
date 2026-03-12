package org.example;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class App {
    public static void main(String[] args) {
        CheeseDataProcessor processor = new CheeseDataProcessor();

        String csvPath = "cheese_data.csv";
        List<Cheese> cheeses = processor.loadCheeseData(csvPath);

        int pasteurized = processor.countPasteurized(cheeses);
        int raw = processor.countRaw(cheeses);
        int organicMoisture = processor.countOrganicMoistureAbove41(cheeses);
        String mostCommonMilk = processor.mostCommonMilkType(cheeses);

        try (FileWriter writer = new FileWriter("output.txt")) {
            writer.write("Number of pasteurized cheeses: " + pasteurized + "\n");
            writer.write("Number of raw cheeses: " + raw + "\n");
            writer.write("Number of organic cheeses with moisture > 41%: " + organicMoisture + "\n");
            writer.write("Most common milk type: " + mostCommonMilk + "\n");
        } catch (IOException e) {
            System.err.println("Error writing file: " + e.getMessage());
        }

        System.out.println("Processing complete. Results were written to output.txt");
    }
}
