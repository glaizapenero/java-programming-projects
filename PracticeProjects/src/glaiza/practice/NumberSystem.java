package com.glaiza.practice;

import java.util.Scanner;

public class NumberSystem {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int choice;
		
		do {
			System.out.println("               \nNUMBER SYSTEM CONVERTION LEARNING TOOL               ");
			System.out.println("Laboratory Examination 2: Menu-Driven Number System Conversion Program");
			System.out.println("\nMENU");
			System.out.println("1. Convert a number");
			System.out.println("2. Exit");
			
			System.out.print("\nChoose an option: ");
			choice = sc.nextInt();
			
			
			if(choice == 1) {
				
				sc.nextLine();
				
				String value;
				int sourceBase;
				int destinationBase;
				
				System.out.print("\nEnter value to convert: ");
				value = sc.nextLine().toUpperCase();
				
				System.out.print("Enter source base (2, 8, 10, 16): ");
				sourceBase = sc.nextInt();
				
				if(sourceBase != 2 && sourceBase != 8 && sourceBase != 10 && sourceBase != 16) {
					System.out.println("Error: " + sourceBase + " is not a supported number system.");
					
					continue;
					
				}
				
				System.out.print("Enter destination base (2, 8, 10, 16): ");
				destinationBase = sc.nextInt();
				
				if(destinationBase != 2 && destinationBase != 8 && destinationBase != 10 && destinationBase != 16) {
					System.out.println("Error: " + destinationBase + " is not a supported number system.");
					
					continue;
					
				}
				
				if(sourceBase == destinationBase) {
					System.out.println("No conversion needed: source and destination number systems are the same.");
					
					continue;
				}
				
				int decimal = 0;
				boolean valid = true;
				
				if(sourceBase == 2) {
					System.out.print("\nConverting " + value + " from Binary (base 2) to Decimal (base 10):");
					
					String sum = "";
					
					for(int i = 0; i < value.length(); i++) {
						char ch = value.charAt(i);
						
						if(ch != '0' && ch != '1') {
							valid = false;
							
							break;
						}
						
						int digit = ch - '0';
						int power = value.length() - 1 - i;
						int result = (int)(digit * Math.pow(2, power));
						
						System.out.println(" Step " + (i + 1) + ": " + digit + " x 2^" + power + " = " + result);
						
						
						decimal += result;
						sum += result;
						
						if(i != value.length() - 1) {
							sum += " + ";
							
						}
					}
					
					if(valid) {
						
						System.out.println("Sum: " + sum + " = " + decimal);
						
					}
					
				}
				
				// OCTAL TO DECIMAL
			}
			
		} while(choice != 2);
		
	}
	
}
