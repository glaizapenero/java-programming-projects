package com.glaiza.javasystem.filehandling;

import java.util.Scanner;
import java.io.File;
import java.io.FileWriter;

public class MonthlyExpenseAnalyzer {

    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        File file = new File("monthly_expense.txt");

        System.out.print("Enter how many expense entries: ");
        int num = sc.nextInt();

        System.out.print("Target monthly budget: ");
        double budget = sc.nextDouble();

        double[] array = readExpense(num);
        double total = computeTotal(array);
        double average = computeAverage(array, total);

        String summary = buildSummaryLine(budget, total, average);

        System.out.println(summary);
        saveExpenseReport(file, summary);
    }

    public static double[] readExpense(int num) {
        double[] array = new double[num];

        for (int i = 0; i < array.length; i++) {
            System.out.printf("Expense %d: ", i + 1);
            array[i] = sc.nextDouble();
        }

        return array;
    }

    public static double computeTotal(double[] array) {
        double total = 0;

        for (int i = 0; i < array.length; i++) {
            total += array[i];
        }

        return total;
    }

    public static double computeAverage(double[] array, double total) {
        return total / array.length;
    }

    public static String buildSummaryLine(double budget, double total, double average) {
        double percentage = (total / budget) * 100;

        if (percentage > 100) {
            return String.format(
                "Total = %.1f, Average = %.1f, %.1f%% of budget%nStatus = Over Budget",
                total, average, percentage
            );
        } else {
            return String.format(
                "Total = %.1f, Average = %.1f, %.1f%% of budget%nStatus = Within Budget",
                total, average, percentage
            );
        }
    }

    public static void saveExpenseReport(File f, String s) {
        try {
            FileWriter fw = new FileWriter(f, true);
            fw.write(s + "\n");
            fw.close();
            System.out.println("\nSaved report to monthly_expense.txt");
        } catch (Exception e) {
            System.out.println("\nCan't save to file");
        }
    }
}