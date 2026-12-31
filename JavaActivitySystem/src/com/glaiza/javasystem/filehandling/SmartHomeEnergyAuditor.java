package com.glaiza.javasystem.filehandling;
import java.util.Scanner; 
import java.io.File; 
import java.io.FileWriter; 

public class SmartHomeEnergyAuditor { 
	public static void main(String[] args) { 
		Scanner console = new Scanner(System.in); 
		File file = new File("energy_audit.txt"); 
		initFile(file);    

		System.out.print("How many devices to scan? ");  
		int devices = console.nextInt(); 

		System.out.printf("Enter wattage for %d devices:%n", devices); 

		int[] usage = scanDevices(console, devices);   

		String check = checkEfficiency(usage);   
		System.out.println(check);  

		saveAudit(file, check); 
	} 
	public static int[] scanDevices(Scanner console, int devices) { 

		int[] usage = new int[devices]; 

		for(int i = 0; i < usage.length; i++) { 
			System.out.print("Device " + (i+1) + ": "); 
			usage[i] = console.nextInt();   
		} 
		return usage;  
	}  
	public static String checkEfficiency(int[] watts) { 

		String print = ""; 

		for(int i = 0; i < watts.length; i++) {  

			int usage = watts[i];     

			if(usage < 200) { 
				print += String.format("%nDevice %d: - Eco Friendly", i+1, usage); 
			}else if(usage >= 200 && usage <= 1500) { 

				print += String.format("%nDevice %d: - Standard", i+1, usage); 
			}else { 
				print += String.format("%nDevice %d: - Power Hog", i+1, usage); 
			} 
		} 
		return print;  
	} 
	public static void initFile(File Cce) { 
		try { 
			if(!Cce.exists()) {  
				Cce.createNewFile(); 
			} 
		}catch(Exception e) { 
			System.out.println("Error: " + e); 
		} 
	} 
	public static void saveAudit(File Cce, String data) { 
		try { 
			FileWriter manunulat = new FileWriter(Cce, true);  
			manunulat.write(data + "\n"); 
			manunulat.close(); 
			System.out.println("\nEnergy audit saved to energy_audit.txt"); 
		}catch(Exception e) { 
			System.out.println("Error: " + e); 
		} 
	} 
}