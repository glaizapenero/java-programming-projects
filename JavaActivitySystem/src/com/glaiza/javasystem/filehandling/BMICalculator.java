package com.glaiza.javasystem.filehandling;
import java.util.Scanner; 
import java.io.FileWriter; 
import java.io.File; 

public class BMICalculator {
	public static void main(String[] args) { 
		Scanner sc = new Scanner(System.in); 

		File file = fileInit(); 

		System.out.print("Enter your weight (kg): "); 
		double weight = sc.nextDouble(); 

		System.out.print("Enter your height (m): "); 
		double height = sc.nextDouble(); 
		sc.nextLine();  

		if (weight <= 0 || height <= 0) { 
			System.out.println("Invalid input."); 
			return; 
		} 

		System.out.print("Ready to see your BMI? [+]yes [-]no: "); 
		String ch = sc.nextLine().trim(); 

		if (!ch.equals("+")) { 
			System.out.println("Okay"); 
			return; 
		} 

		double bmi = getBmi(weight, height); 
		String bmiClass = getBmiClass(bmi); 
		String result = formatResult(weight, height, bmi, bmiClass); 

		System.out.println(result); 

		saveResult(file, result); 
	} 

	// ------------------ REQUIRED METHODS ------------------ 

	public static File fileInit() { 
		return new File("bmi.txt"); 
	} 

	public static double getBmi(double weight, double height) { 
		return weight / (height * height); 
	} 

	public static String getBmiClass(double bmi) { 
		if (bmi < 18.5) return "Underweight"; 
		else if (bmi < 25) return "Normal"; 
		else if (bmi < 30) return "Overweight"; 
		else if (bmi < 35) return "Obesity 1"; 
		else if (bmi < 40) return "Obesity 2"; 
		else return "Obesity 3"; 
	} 

	public static String formatResult(double weight, double height, double bmi, String clas) { 
		return "Weight: " + weight + 
				"\nHeight: " + height + 
				"\nBMI: " + String.format("%.2f", bmi) + 
				"\nBMI Class: " + clas + "\n"; 
	} 

	public static void saveResult(File file, String content) { 
		try { 
			FileWriter writer = new FileWriter(file, true); 
			writer.write(content + "\n"); 
			writer.close(); 
			System.out.println("BMI Saved Successfully!"); 
		} catch (Exception e) { 
			System.out.println("Something went wrong: " + e.getMessage()); 
		} 
	} 
}