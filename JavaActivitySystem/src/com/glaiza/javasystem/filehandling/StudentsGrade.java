package com.glaiza.javasystem.filehandling;
import java.io.File; 
import java.io.FileWriter; 
import java.util.Scanner; 

public class StudentsGrade { 
	public static void main(String[] args) { 
		Scanner sc = new Scanner(System.in); 
		File f = new File("class_records.txt"); 

		initFile(f); 

		System.out.print("How many students in the class? "); 
		int count = sc.nextInt(); 

		String data = ""; 

		double[] grades = collectGrades(sc, count); 
		for (int i = 0; i < grades.length; i++) { 
			data += String.format("Student %d: %.2f - %s%n", (i + 1), grades[i], 
					evaluateStatus(grades[i])); 
		} 
		exportResults(f, data); 
		System.out.println(data); 

		System.out.println("Saved records to " + f.getName()); 

	} 

	public static double[] collectGrades(Scanner sc, int count) { 
		double[] grades = new double[count]; 

		System.out.printf("Enter grades for %d students:%n", (count)); 

		for (int i = 0; i < grades.length; i++) { 
			System.out.printf("Student %d: ", (i + 1)); 
			grades[i] = sc.nextDouble(); 
		} 
		return grades; 
	} 

	public static String evaluateStatus(double grade) { 
		if (grade >= 90) { 
			return "Dean's Lister"; 

		} else if (grade >= 75) { 
			return "Passed"; 
		} else { 
			return "Failed"; 
		} 
	} 

	public static void initFile(File f) { 
		try { 
			if (!f.exists()) { 
				f.createNewFile(); 
			} 
		} catch (Exception e) { 
			System.out.println("Error: " + e); 
		} 
	} 

	public static void exportResults(File f, String data) { 
		try { 
			FileWriter fw = new FileWriter(f); 
			fw.write(data); 
			fw.close(); 
		} catch (Exception e) { 
			// TODO: handle exception 
			System.out.println("Error: " + e); 
		} 
	} 
}