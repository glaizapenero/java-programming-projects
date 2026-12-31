package com.glaiza.javasystem.filehandling;
import java.io.FileWriter;
import java.util.Scanner;

public class StudentAttendanceAuditor {
    public static void main(String[] args) {

        double[] attendance = inputAttendance();
        StringBuilder report = new StringBuilder();

        for (int i = 0; i < attendance.length; i++) {
            String category = checkStatus(attendance[i]);

            System.out.printf("Student %d: %.1f%% - %s%n",
                    (i + 1), attendance[i], category);

            report.append(String.format("Student %d: %.1f%% - %s%n",
                    (i + 1), attendance[i], category));
        }

        saveAudit(report.toString());
        System.out.println("Saved report to attendance_audit.txt");
    }

    public static double[] inputAttendance() {
        Scanner sc = new Scanner(System.in);

        System.out.print("How many students? ");
        int count = sc.nextInt();
        double[] array = new double[count];

        System.out.println("Enter attendance percentages:");
        for (int i = 0; i < count; i++) {
            System.out.printf("Student %d: ", (i + 1));
            array[i] = sc.nextDouble();
        }

        return array;
    }

    public static String checkStatus(double percent) {
        if (percent >= 95) {
            return "Perfect Attendance";
        } else if (percent >= 75) {
            return "Good Attendance";
        } else {
            return "Poor Attendance";
        }
    }

    public static void saveAudit(String data) {
        try {
            FileWriter fw = new FileWriter("attendance_audit.txt");
            fw.write(data);
            fw.close();
        } catch (Exception e) {
            System.out.println("Error saving report: " + e.getMessage());
        }
    }
}
	
	

