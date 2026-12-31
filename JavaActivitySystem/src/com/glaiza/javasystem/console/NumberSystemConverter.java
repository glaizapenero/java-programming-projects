package com.glaiza.javasystem.console;

import java.util.Scanner;

public class NumberSystemConverter {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int choice;
		
		do {
			
			System.out.println("\n===== NUMBER SYSTEM CONVERTER =====");
			System.out.println("1. Decimal to Binary");
			System.out.println("2. Binary to Decimal");
			System.out.println("3. Decimal to Octal");
			System.out.println("4. Octal to Decimal");
			System.out.println("5. Decimal to Hexadecimal");
			System.out.println("6. Hexadecimal to Decimal");
			System.out.println("7. Exit");
			
			System.out.print("\nEnter Chocie: ");
			choice = sc.nextInt();
			
			switch(choice) {
			
			case 1:    // DECIMAL TO BINARY
				
				int decimal;
				int quotient;
				int remainder;
				
				String binary = "";
				
				System.out.print("\nEnter Decimal Number: ");
				decimal = sc.nextInt();
				
				quotient = decimal;
				
				System.out.println("\n=== STEP-BY-STEP PROESS ===");
				
				while(quotient > 0) {
					remainder = quotient % 2;
					
					System.out.println(quotient + " / 2 = " + (quotient / 2) + " remainder " + remainder);
					
					binary = remainder + binary;
					quotient  = quotient / 2;
						
				}
				
				System.out.println("\nBinary Equivalent: " + binary);
				
				break;
				
				
			case 2: // BINARY TO DECIMAL
				
				sc.nextLine();
				
				String bin;
				int  decimalResult = 0;
				
				System.out.print("\nEnter Binary Number: ");
				bin = sc.nextLine();
				
				System.out.println("\n=== STEP-BY-STEP PROESS ===");
				
				for(int i = 0; i < bin.length(); i++) {
					
					int digit = bin.charAt(i) - '0';
					int power = bin.length() - 1 -i;
					
					int value = (int)(digit * Math.pow(2, power));
					
					System.out.println(
							digit + " x 2^" +
							power +
							" = " +
							value
						);
					
					decimalResult += value;
					
				}
				
				System.out.println("\nDecimal Equivalent: " + decimalResult);
				
				break;
				
				
			case 3: // DECIMAL TO OCTAL
				int decOct;
				int remOct;
				
				String octal = "";
				
				System.out.print("\nEnter Decimal Number: ");
				decOct = sc.nextInt();
				
				System.out.println("\n=== STEP-BY-STEP PROESS ===");
				
				while(decOct > 0) {
					
					remOct = decOct % 8;
					
					System.out.println(decOct + " / 8 = " + (decOct / 8) + " remainder " + remOct);
					
					octal = remOct + octal;
					decOct = decOct / 8;
					
				}
				System.out.println("\nOctal Equivalent: " + octal);
				
				break;
				
			case 4: // OCTAL TO DECIMAL
				
				sc.nextLine();
				
				String oct;
				int octDecimal = 0;
				
				System.out.print("\nEnter Octal Number: ");
				oct = sc.nextLine();
				
				System.out.println("\n=== STEP-BY-STEP PROESS ===");
				for(int i = 0; i < oct.length(); i++) {
					int digit = oct.charAt(i) - '0';
					int power = oct.length() - 1 -i;
					
					int value = (int)(digit * Math.pow(8, power));
					
					System.out.println(digit + " x 8^" + power + " = " + value);
					
					octDecimal += value;
					
				}
				
				System.out.println("\nDecimal Equivalent: " + octDecimal);
				
				break;
				
			case 5: // DECIMAL TO HEXADECIMAL
				
				int decHex;
				int remHex;
				
				String hex = "";
				
				char[] hexDigits = {
                        '0','1','2','3',
                        '4','5','6','7',
                        '8','9','A','B',
                        'C','D','E','F'
                    };
				
				System.out.print("\nEnter Decimal Number: ");
				decHex = sc.nextInt();
				
				System.out.println("\n=== STEP-BY-STEP PROCESS ===");
				
				while(decHex > 0) {
					
					remHex = decHex % 16;
					
					System.out.println(decHex + " / 16 = " + (decHex / 16) + " remainder " + hexDigits[remHex]);
					
					decHex = decHex / 16;
					
				}
				
				System.out.println("\nHexadecimal Equivalent: " + hex);
				
				break;
				
			case 6: // HEXADECIMAL TO DECIMAL
				
				sc.nextLine();
				
				String hexadecimal;
				int hexDecimal = 0;
				
				System.out.print("\nEnter Hexadecimal Number: ");
				hexadecimal = sc.nextLine().toUpperCase();
				
				System.out.println("\n=== STEP-BY-STEP PROCESS ===");
				
				for(int i = 0; i < hexadecimal.length(); i++) {
					char ch = hexadecimal.charAt(i);
					
					int value;
					
					if(ch >= '0' && ch <= '9') {
						value = ch - '0';
						
					} else {
						value = ch - 'A' + 10;
						
					} 
					int power = hexadecimal.length() - 1 -i;
					
					int result = (int)(value * Math.pow(16, power));
					
					System.out.println(value + " x 16^" + power + " = " + result);
					
					hexDecimal += result;
				}
				
				System.out.println("\nDecimal Equivalent: " + hexDecimal);
				
				break;
				
				
			case 7: 
				System.out.println("\nProgram Ended.");
				
				break; 
				
				default:
					System.out.println("\nInvalid Choice.");
					
			}
			
		} while (choice != 7);
		
		sc.close();
	}

}
