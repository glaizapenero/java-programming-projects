package com.glaiza.javasystem.filehandling;

import java.io.*;
import java.util.*;

public class BookStoreDailySalesReportSystem {

	// File names
	private static final String INPUT_FILE = "sales.txt";
	private static final String OUTPUT_FILE = "daily_sales.txt";

	public static void main(String[] args) {

		File salesFile = new File(INPUT_FILE);

		// Step 1: Create sample file if it does not exist
		createSampleFile(salesFile);

		// Step 2: Read sales data and generate report
		generateSalesReport(salesFile);
	}

	// Method to create sample sales file
	private static void createSampleFile(File file) {

		if (!file.exists()) {

			try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {

				writer.println(6);
				writer.println("450.00 1200.50 350.75 2500.00 890.00 150.00");

				System.out.println("sales.txt was missing.");
				System.out.println("Sample file created successfully.\n");

			} catch (IOException e) {

				System.out.println("Error creating sample file: " + e.getMessage());
			}
		}
	}

	// Method to process sales and create report
	private static void generateSalesReport(File file) {

		try (
				Scanner sc = new Scanner(file);
				PrintWriter writer = new PrintWriter(new FileWriter(OUTPUT_FILE, true))
				) {

			// Validate if file contains integer
			if (!sc.hasNextInt()) {
				System.out.println("Invalid file format.");
				return;
			}

			int numberOfBooks = sc.nextInt();

			// Validate number of books
			if (numberOfBooks <= 0) {
				System.out.println("No sales data available.");
				return;
			}

			double[] prices = new double[numberOfBooks];

			// Read prices
			for (int i = 0; i < numberOfBooks; i++) {

				if (!sc.hasNextDouble()) {
					System.out.println("Invalid price data in file.");
					return;
				}

				prices[i] = sc.nextDouble();
			}

			// Initialize values
			double totalRevenue = 0;
			double highestPrice = prices[0];
			double lowestPrice = prices[0];
			int premiumBooks = 0;

			// Process data
			for (double price : prices) {

				totalRevenue += price;

				if (price > highestPrice) {
					highestPrice = price;
				}

				if (price < lowestPrice) {
					lowestPrice = price;
				}

				if (price >= 1000) {
					premiumBooks++;
				}
			}

			double averagePrice = totalRevenue / numberOfBooks;

			// Write report
			writer.println("========== BOOKSTORE DAILY SALES REPORT ==========");
			writer.println("Date: " + new Date());

			writer.println("\nBOOK PRICES:");
			for (int i = 0; i < prices.length; i++) {
				writer.printf("Book %d: ₱%,.2f%n", (i + 1), prices[i]);
			}

			writer.println("\nSALES SUMMARY:");
			writer.println("Total Books Processed: " + numberOfBooks);
			writer.printf("Total Revenue: ₱%,.2f%n", totalRevenue);
			writer.printf("Average Price: ₱%,.2f%n", averagePrice);
			writer.printf("Highest Price: ₱%,.2f%n", highestPrice);
			writer.printf("Lowest Price: ₱%,.2f%n", lowestPrice);
			writer.println("Premium Books (>= ₱1000): " + premiumBooks);

			writer.println("==================================================\n");

			System.out.println("Daily sales report generated successfully.");
			System.out.println("Report saved to: " + OUTPUT_FILE);

		} catch (FileNotFoundException e) {

			System.out.println("Input file not found.");

		} catch (IOException e) {

			System.out.println("Error processing files: " + e.getMessage());
		}
	}
}