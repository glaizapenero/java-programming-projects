package com.glaiza.javasystem.filehandling;
import java.util.*; 
import java.io.*; 

public class WaterConsumptionCostAnalyzer {
	static Scanner sc = new Scanner(System.in);  
	public static void main(String[] args) { 

		File file = new File("water_usage_report.txt"); 

		System.out.print("How many households? "); 
		int num = sc.nextInt(); 

		double[] array = array(sc, num);  
		computeCost(array);  

		String data = print(array,computeCost(array)); 
		System.out.println(data); 

		savefile(file, data); 
		System.out.println(savefile(file, data)); 

	} 
	public static String print(double[]array, double computeCost) {  
		String bruh = " "; 
		for(int i = 0; i < array.length; i++) { 
			double cubic = array[i]; 
			if(cubic <= 20) { 
				computeCost = cubic * 25;  
				bruh += String.format("\nHousehold %d: %.2f m³, Cost = %.2f", 
						i+1, cubic, computeCost); 
			}else if(cubic > 20){ 
				double pre = cubic - 20; 
				double pro = pre * 30;  
				computeCost = (20 * 25) + pro;  
				bruh += String.format("\nHousehold %d: %.2f m³, Cost = %.2f", 
						i+1, cubic, computeCost); 
			} 
		} 
		return bruh;  
	} 
	public static double[] array(Scanner sc, int num) { 
		double [] array = new double[num]; 


		for(int i = 0; i < array.length; i++) {   
			System.out.print("Household 1 consumption (m³): "); 
			array[i] = sc.nextDouble();   
		}  
		return array;   
	} 

	public static double computeCost(double [] array) { 
		double calculate = 0; 

		for(int i = 0; i<array.length; i++) { 
			double cubic = array[i]; 
			if(cubic <= 20) { 
				calculate = cubic*25;  
			}else if(cubic > 20){ 
				double pre = cubic - 20; 
				calculate = (20 * 25) + (pre * 30);   
			} 
		}   

		return calculate; 
	} 
	public static String savefile(File file, String data) { 
		String bruh = ""; 
		try { 
			FileWriter fw = new FileWriter(file);  
			fw.write(data); 
			fw.close(); 
			bruh += ("\nSaved report to water_usage_report.txt"); 
		} catch (Exception e) { 
			bruh += ("error" + e); 
		} 
		return bruh; 
	} 
}
