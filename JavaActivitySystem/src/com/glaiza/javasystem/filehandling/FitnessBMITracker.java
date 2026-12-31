package com.glaiza.javasystem.filehandling;

import java.util.Scanner;
import java.io.FileWriter;
import java.io.File;

public class FitnessBMITracker {

    public static void main(String[] args) {

        Scanner thunder = new Scanner(System.in);
        File file = new File("bmi_report.txt");

        System.out.print("How many people: ");
        int num = thunder.nextInt();

        double[] height = new double[num];
        double[] weight = new double[num];

        for (int i = 0; i < num; i++) {
            System.out.printf("Person %d weight (kg): ", i + 1);
            weight[i] = thunder.nextDouble();

            System.out.printf("Person %d height (m): ", i + 1);
            height[i] = thunder.nextDouble();
        }

        String data = computeBMI(weight, height);

        System.out.println(data);

        saveToFile(file, data);
    }

    public static String computeBMI(double[] weight, double[] height) {

        StringBuilder data = new StringBuilder();

        for (int i = 0; i < height.length; i++) {
            double h = height[i];
            double w = weight[i];

            double bmi = w / (h * h);

            if (bmi >= 30) {
                data.append(String.format(
                        "Person %d: %.1f kg, %.2f m, BMI = %.1f, Category = Obese%n",
                        i + 1, w, h, bmi));
            } else if (bmi > 25) {
                data.append(String.format(
                        "Person %d: %.1f kg, %.2f m, BMI = %.1f, Category = Overweight%n",
                        i + 1, w, h, bmi));
            } else if (bmi > 18.5) {
                data.append(String.format(
                        "Person %d: %.1f kg, %.2f m, BMI = %.1f, Category = Normal%n",
                        i + 1, w, h, bmi));
            } else {
                data.append(String.format(
                        "Person %d: %.1f kg, %.2f m, BMI = %.1f, Category = Underweight%n",
                        i + 1, w, h, bmi));
            }
        }

        return data.toString();
    }

    public static void saveToFile(File file, String data) {
        try {
            FileWriter fw = new FileWriter(file);
            fw.write(data);
            fw.close();
            System.out.println("Saved report to bmi_report.txt");
        } catch (Exception e) {
            System.out.println("Unable to record to bmi_report.txt");
        }
    }
}