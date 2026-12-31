package com.glaiza.javasystem.filehandling;
import java.io.FileWriter; 
import java.io.IOException; 
import java.util.Scanner; 

public class HighwaySpeedMonitor { 
	public static void main(String[] args) { 

		// Capture speeds 
		int[] speeds = captureSpeeds(); 

		// Build report 
		StringBuilder report = new StringBuilder(); 
		for (int i = 0; i < speeds.length; i++) { 
			String status = analyzeSpeed(speeds[i]); 
			String line = String.format("Vehicle %d: %d km/h - %s%n", (i + 1), 
					speeds[i], status); 
			System.out.print(line);   // Console output 
			report.append(line);      // Append to report for file 
		} 

		// Save report to file 
		saveLog(report.toString()); 
	} 

	// Method 1: Capture speeds dynamically 
	public static int[] captureSpeeds() { 
		Scanner sc = new Scanner(System.in); 

		System.out.print("How many vehicles to capture? "); 
		int count = sc.nextInt(); 

		int[] speeds = new int[count]; 
		System.out.println("Enter speed for " + count + " vehicles:"); 

		for (int i = 0; i < count; i++) { 
			System.out.printf("Vehicle %d: ", (i + 1)); 
			speeds[i] = sc.nextInt(); 
		} 

		return speeds; 
	} 

	// Method 2: Analyze speed and categorize 
	public static String analyzeSpeed(int speed) { 
		if (speed > 100) { 
			return "Speeding Violation"; 
		} else if (speed >= 60) { 
			return "Safe Speed"; 
		} else { 
			return "Traffic Obstruction"; 
		} 
	} 
	// Method 3: Save log to file 
	public static void saveLog(String data) { 
		try (FileWriter writer = new FileWriter("traffic_log.txt")) { 
			writer.write(data); 
			System.out.println("\nSaved log to traffic_log.txt"); 
		} catch (IOException e) { 
			System.out.println("Error saving log: " + e.getMessage()); 
		} 
	} 
}