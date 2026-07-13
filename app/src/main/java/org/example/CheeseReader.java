package org.example;

import java.io.*;
import java.util.ArrayList;

public class CheeseReader {

    public static ArrayList<Cheese> readCheeseFile(String fileName) {

        ArrayList<Cheese> cheeses = new ArrayList<>();

        try {

            BufferedReader br = new BufferedReader(new FileReader(fileName));

            String header = br.readLine();

            String[] headers = header.split(",", -1);

            int milkTreatmentIndex = -1;
            int organicIndex = -1;
            int moistureIndex = -1;
            int milkTypeIndex = -1;

            for (int i = 0; i < headers.length; i++) {

                String column = headers[i].trim();

                switch (column) {

                    case "MilkTreatmentTypeEn":
                        milkTreatmentIndex = i;
                        break;

                    case "Organic":
                        organicIndex = i;
                        break;

                    case "MoisturePercent":
                        moistureIndex = i;
                        break;

                    case "MilkTypeEn":
                        milkTypeIndex = i;
                        break;
                }
            }

            if (milkTreatmentIndex == -1 ||
                    organicIndex == -1 ||
                    moistureIndex == -1 ||
                    milkTypeIndex == -1) {

                throw new IllegalArgumentException("Required columns were not found.");
            }

            String line;
            while ((line = br.readLine()) != null) {

                String[] values = line.split(",", -1);


                // Skip rows that don't have enough columns
                if (values.length <= milkTypeIndex) {
                    continue;
                }


                try {

                    String milkTreatment =
                            values[milkTreatmentIndex].trim();

                    String organicValue =
                            values[organicIndex].trim();

                    String moistureValue =
                            values[moistureIndex].trim();

                    String milkType =
                            values[milkTypeIndex].trim();


                    // Skip missing data
                    if (milkTreatment.isEmpty()
                            || organicValue.isEmpty()
                            || moistureValue.isEmpty()
                            || milkType.isEmpty()) {

                        continue;
                    }
                    int organic = Integer.parseInt(organicValue);
                    double moisture = Double.parseDouble(moistureValue);

                    cheeses.add(
                            new Cheese(
                                    milkTreatment,
                                    organic,
                                    moisture,
                                    milkType));

                } catch (Exception e) {
                }
            }
            br.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("Cheeses loaded: " + cheeses.size());
        return cheeses;
    }
}