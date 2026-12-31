package com.glaiza.javasystem.filehandling;
import java.io.FileWriter; 
import java.io.IOException; 
import java.util.Scanner; 

public class GameServerLatencyChecker { 
	public static void main(String[] args) { 
		Scanner sc = new Scanner(System.in);

		// Ask for number of servers 
		System.out.print("How many servers to test? "); 
		int numServers = sc.nextInt(); 

		int[] pings = new int[numServers]; 
		String[] statuses = new String[numServers]; 

		// Input ping values 
		for (int i = 0; i < numServers; i++) { 
			System.out.print("Enter ping for Server " + (i + 1) + ": "); 
			pings[i] = sc.nextInt(); 

			//  Categorize connection quality 
			if (pings[i] < 50) { 
				statuses[i] = "Excellent (Competitive)"; 
			} else if (pings[i] <= 150) { 
				statuses[i] = "Good (Playable)"; 
			} else { 
				statuses[i] = "Laggy (Unstable)"; 
			} 
		} 

		//  Console Output 
		System.out.println("\n--- SERVER REPORT ---"); 
		for (int i = 0; i < numServers; i++) { 
			System.out.println("Server " + (i + 1) + ": " + pings[i] + " ms - " + statuses[i]); 
		} 

		//  File Output 
		try (FileWriter writer = new FileWriter("server_status.txt")) { 
			for (int i = 0; i < numServers; i++) { 
				writer.write("Server " + (i + 1) + ": " + pings[i] + " ms - " + statuses[i] + "\n"); 
			} 
			System.out.println("\nReport saved to server_status.txt"); 
		} catch (IOException e) { 
			System.out.println("Error saving file: " + e.getMessage()); 
		} 
		sc.close(); 
	} 
}