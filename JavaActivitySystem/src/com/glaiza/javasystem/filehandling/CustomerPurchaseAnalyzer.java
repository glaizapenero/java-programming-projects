package com.glaiza.javasystem.filehandling;
import java.util.Scanner; 
import java.io.FileWriter; 
import java.io.IOException; 

public class CustomerPurchaseAnalyzer {

	// Method 1: Input purchase amounts 
	public static double[] inputPurchases() { 
		Scanner sc = new Scanner(System.in); 

		System.out.print("How many customers? "); 
		int numCustomers = sc.nextInt(); 

		double[] purchases = new double[numCustomers]; 

		System.out.println("Enter purchase amounts for " + numCustomers + " customers:"); 
		for (int i = 0; i < numCustomers; i++) { 
			System.out.print("Customer " + (i + 1) + ": "); 
			purchases[i] = sc.nextDouble(); 
		} 

		return purchases; 
	} 

	// Method 2: Categorize based on purchase amount 
	public static String getCategory(double amount) { 
		if (amount >= 5000) { 
			return "VIP Customer"; 
		} else if (amount >= 1000) { 
			return "Regular Customer"; 
		} else { 
			return "Occasional Customer"; 
		} 
	} 

	// Method 3: Save results to file 
	public static void saveToFile(String text) { 
		try { 
			FileWriter writer = new FileWriter("customer_report.txt"); 
			writer.write(text); 
			writer.close(); 
			System.out.println("\nSaved report to customer_report.txt"); 
		} catch (IOException e) { 
			System.out.println("An error occurred while saving the file."); 
		} 
	} 

	// Main method 
	public static void main(String[] args) { 
		double[] purchases = inputPurchases(); 
		StringBuilder report = new StringBuilder(); 

		for (int i = 0; i < purchases.length; i++) { 
			String category = getCategory(purchases[i]); 
			String line = "Customer " + (i + 1) + ": ₱" + purchases[i] + " - " + category; 
			System.out.println(line); 
			report.append(line).append("\n"); 
		} 

		saveToFile(report.toString()); 
	} 
}