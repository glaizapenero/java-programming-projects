package com.glaiza.javasystem.filehandling;

import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

public class TemperatureTrackerReport {

    public static void main(String[] args) {

        File file = new File("src/com/glaiza/javasystem/filehandling/reports.txt");
        Scanner sc = new Scanner(System.in);

        double min = Double.MAX_VALUE;
        double max = Double.MIN_VALUE;
        double total = 0;

        initFile(file);

        System.out.println(divider("TEMPERATURE TRACKER REPORT"));

        System.out.print("Enter number of days to record: ");
        int days = sc.nextInt();

        if (days <= 0) {
            System.out.println("Invalid number of days!");
            return;
        }

        double[] temps = getTemps(sc, days);

        saveToFile(file, divider("TEMPERATURE TRACKER REPORT"));

        for (int i = 0; i < temps.length; i++) {

            String line = String.format(
                "Day %d: %.1f°C -> %s",
                (i + 1), temps[i], desc(temps[i])
            );

            System.out.println(line);
            saveToFile(file, line);

            max = Math.max(max, temps[i]);
            min = Math.min(min, temps[i]);
            total += temps[i];
        }

        System.out.println(divider("STATISTICAL RESULTS"));
        saveToFile(file, divider("STATISTICAL RESULTS"));

        String stats = String.format(
            "Highest Temperature : %.2f°C%n" +
            "Lowest Temperature  : %.2f°C%n" +
            "Average Temperature : %.2f°C%n",
            max, min, total / days
        );

        System.out.println(stats);
        saveToFile(file, stats);

        saveToFile(file, divider("END OF REPORT"));
    }

    // ================= METHODS =================

    public static double[] getTemps(Scanner sc, int days) {
        double[] temps = new double[days];

        for (int i = 0; i < temps.length; i++) {
            System.out.printf("Enter temperature for Day %d: ", (i + 1));
            temps[i] = sc.nextDouble();
        }

        return temps;
    }

    public static String desc(double temp) {
        if (temp >= 35) return "Very Hot";
        else if (temp >= 30) return "Hot";
        else if (temp >= 25) return "Warm";
        else return "Cold";
    }

    public static void initFile(File file) {
        try {
            if (!file.exists()) {
                file.createNewFile();
            }
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    public static void saveToFile(File file, String data) {
        try {
            FileWriter writer = new FileWriter(file, true);
            writer.write(data + "\n");
            writer.close();
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    public static String divider(String title) {
        return "-----------------------------------------\n\t"
                + title +
                "\n-----------------------------------------";
    }
}