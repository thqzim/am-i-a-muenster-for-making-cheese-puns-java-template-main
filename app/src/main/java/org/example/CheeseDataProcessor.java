package org.example;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CheeseDataProcessor {

    public List<Cheese> loadCheeseData(String filePath) {
        List<Cheese> cheeses = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] parts = splitCSV(line);

                if (parts.length < 10) continue;

                String milkTreatment = parts[9].trim();
                String organicStr = parts[6].trim();
                String moistureStr = parts[3].trim();
                String milkType = parts[8].trim();

            if (milkTreatment.isEmpty() || organicStr.isEmpty() || milkType.isEmpty()) 
                continue;

            boolean organic = organicStr.equals("1");

            Double moisture = null;
            try {
                moisture = Double.valueOf(moistureStr);
            } catch (NumberFormatException ignored) {}

            cheeses.add(new Cheese(milkTreatment, organic, moisture, milkType));
        }
    } catch (IOException e) {
        System.err.println("Error reading file: " + e.getMessage());
    }

    return cheeses;
}


private String[] splitCSV(String line) {
    List<String> tokens = new ArrayList<>();
    boolean insideQuotes = false;
    StringBuilder sb = new StringBuilder();

    for (char c : line.toCharArray()) {
        if (c == '"') {
            insideQuotes = !insideQuotes;
        } else if (c == ',' && !insideQuotes) {
            tokens.add(sb.toString());
            sb.setLength(0);
        } else {
            sb.append(c);
        }
    }
    tokens.add(sb.toString());
    return tokens.toArray(String[]::new);
}

public int countPasteurized(List<Cheese> cheeses) {
    int count = 0;
    for (Cheese c : cheeses) {
        if (c.getMilkTreatment().equalsIgnoreCase("Pasteurized")) {
            count++;
        }
    }
    return count;
}

public int countRaw(List<Cheese> cheeses) {
    int count = 0;
    for (Cheese c : cheeses) {
        if (c.getMilkTreatment().equalsIgnoreCase("Raw Milk")) {
            count++;
        }
    }
    return count;
}

public int  countOrganicMoistureAbove41(List<Cheese> cheeses) {
    int count = 0;
    for (Cheese c : cheeses) {
        if (c.isOrganic() && c.getMoisture() != null && c.getMoisture() > 41.0) {
            count++;
        }
    }
    return count;
}

public String mostCommonMilkType(List<Cheese> cheeses) {
    Map<String, Integer> freq = new HashMap<>();

    for (Cheese c : cheeses) {
        freq.put(c.getMilkType(), freq.getOrDefault(c.getMilkType(), 0) + 1);
    }

    String best = null;
    int max = 0;

    for (String type : freq.keySet()) {
        if (freq.get(type) > max) {
            max = freq.get(type);
            best = type;
        }
    }
    
    return best;
}
}
