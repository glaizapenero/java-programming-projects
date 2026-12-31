package com.glaiza.javasystem.console;

import java.util.Scanner;
public class SimplePayroll {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		// Input
		System.out.print("Enter employee name: ");
		String name = sc.nextLine();
		
		System.out.print("Enter hours worked: ");
		double hours = sc.nextDouble();
		
		System.out.print("Enter hourly rate: ");
		double rate = sc.nextDouble();
		
		// Computation
		double gross = hours * rate;
		if (hours > 40) {
			double overtime = (hours - 40) * rate * 0.5;
			gross += overtime;
			
		}
		  // Output 
	       System.out.println("\n--- PAYSLIP ---"); 
	       System.out.printf("Name   : %s%n", name); 
	       System.out.printf("Hours  : %.1f%n", hours); 
	       System.out.printf("Rate   : %.1f%n", rate); 
	       System.out.printf("Gross  : %.2f%n", gross); 
	       sc.close(); 
	   } 
	} 
