package com.glaiza.javasystem.console;

import java.util.Scanner;
public class WaterBill {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter customer name: ");
		String name = sc.nextLine();
		
		System.out.print("Enter water consumption (cu. m): ");
		double water = sc.nextDouble();
		
		System.out.print("Enter rate per cu. m: ");
		double rate = sc.nextDouble();
		
		double bill = water * rate;
		
		
		if(water > 30) {
			double surcharge = (water - 30) * rate * 0.25;
			
			System.out.println("\n---WATER BILL---");
			System.out.printf("\nCustomer  : %s", name);
			System.out.printf("\nConsumption: %.1f cu. m", water);
			System.out.printf("\nRate    : %.1f", rate);
			System.out.printf("\nTotal Bill : %.2f", surcharge);
		}else {
			System.out.println("--- WATER BILL ---");
			System.out.printf("\nCustomer  : %s", name);
			System.out.printf("\nConsumption: %.1f cu. m", water);
			System.out.printf("\nRate    : %.1f", rate);
			System.out.printf("\nTotal Bill : %.2f", bill);
		}
	}
}

