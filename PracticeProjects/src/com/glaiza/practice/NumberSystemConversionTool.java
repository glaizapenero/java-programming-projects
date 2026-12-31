package com.glaiza.practice;

import java.util.Scanner;

public class NumberSystemConversionTool {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int choice;

		do {

			System.out.println("\nNUMBER SYSTEM CONVERSION LEARNING TOOL");
			System.out.println("Laboratory Examination 2: Menu-Driven Number System Conversion Program");

			System.out.println("\nMENU");
			System.out.println("1. Convert a number");
			System.out.println("2. Exit");

			System.out.print("Choose an option: ");
			choice = sc.nextInt();

			if(choice == 1) {

				sc.nextLine();

				String value;
				int sourceBase;
				int destinationBase;

				System.out.print("Enter value to convert: ");
				value = sc.nextLine().toUpperCase();

				System.out.print("Enter source base (2, 8, 10, 16): ");
				sourceBase = sc.nextInt();

				if(sourceBase != 2 && sourceBase != 8 && sourceBase != 10 && sourceBase != 16) {

					System.out.println("Error: " + sourceBase + " is not a supported number system.");

					continue;
				}

				System.out.print("Enter destination base (2, 8, 10, 16): ");
				destinationBase = sc.nextInt();

				if(destinationBase != 2 && destinationBase != 8 && destinationBase != 10 &&	destinationBase != 16) {

					System.out.println("Error: " + destinationBase + " is not a supported number system.");

					continue;
				}

				if(sourceBase == destinationBase) {

					System.out.println("No conversion needed: source and destination number systems are the same.");

					continue;
				}

				int decimal = 0;
				boolean valid = true;

				// Binary to Decimal

				if(sourceBase == 2) {

					System.out.println("\nConverting " + value + " from Binary (base 2) to Decimal (base 10):");

					String sum = "";

					for(int i = 0; i < value.length(); i++) {

						char ch = value.charAt(i);

						if(ch != '0' && ch != '1') {

							valid = false;
							break;
						}

						int digit = ch - '0';

						int power = value.length() - 1 - i;

						int result =
								(int)(digit * Math.pow(2, power));

						System.out.println("Step " + (i + 1) + ": " + digit + " × 2^" +	power + " = " + result);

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

				// Octal to Decimal

				else if(sourceBase == 8) {

					System.out.println("\nConverting " + value + " from Octal (base 8) to Decimal (base 10):");

					String sum = "";

					for(int i = 0; i < value.length(); i++) {

						char ch = value.charAt(i);

						if(ch < '0' || ch > '7') {

							valid = false;
							break;
						}

						int digit = ch - '0';

						int power = value.length() - 1 - i;

						int result =
								(int)(digit * Math.pow(8, power));

						System.out.println("Step " + (i + 1) + ": " + digit + " × 8^" + power + " = " + result);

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

				// Decimal input

				else if(sourceBase == 10) {

					for(int i = 0; i < value.length(); i++) {

						char ch = value.charAt(i);

						if(ch < '0' || ch > '9') {

							valid = false;
							break;
						}
					}

					if(valid) {

						for(int i = 0; i < value.length(); i++) {

							int digit =
									value.charAt(i) - '0';

							decimal =
									decimal * 10 + digit;
						}
					}
				}

				// Hexadecimal to Decimal

				else if(sourceBase == 16) {

					System.out.println("\nConverting " + value + " from Hexadecimal (base 16) to Decimal (base 10):");

					String sum = "";

					for(int i = 0; i < value.length(); i++) {

						char ch = value.charAt(i);

						int digit;

						if(ch >= '0' && ch <= '9') {

							digit = ch - '0';

						}

						else if(ch >= 'A' && ch <= 'F') {

							digit = ch - 'A' + 10;
						}

						else {

							valid = false;
							break;
						}

						int power = value.length() - 1 - i;

						int result =
								(int)(digit * Math.pow(16, power));

						System.out.println("Step " + (i + 1) + ": " + ch + " × 16^" + power + " = " + result
								);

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

				if(!valid) {

					if(sourceBase == 2) {

						System.out.println("Error: " + value + " is not a valid Binary (base 2) value.");
					}

					else if(sourceBase == 8) {

						System.out.println("Error: " + value + " is not a valid Octal (base 8) value.");
					}

					else if(sourceBase == 10) {

						System.out.println("Error: " + value + " is not a valid Decimal (base 10) value.");
					}

					else if(sourceBase == 16) {

						System.out.println("Error: " + value + " is not a valid Hexadecimal (base 16) value.");
					}

					continue;
				}

				String answer = "";

				// Decimal to Binary

				if(destinationBase == 2) {

					System.out.println("\nStep 2: Convert Decimal (base 10) to Binary (base 2).");

					int quotient = decimal;

					int step = 1;

					while(quotient > 0) {

						int remainder = quotient % 2;

						System.out.println(quotient + " ÷ 2 = " + (quotient / 2) + ", remainder " + remainder);

						answer = remainder + answer;

						quotient = quotient / 2;

						step++;
					}

					System.out.println("Read remainders from bottom to top: " + answer);
				}

				// Decimal to Octal

				else if(destinationBase == 8) {

					System.out.println("\nStep 2: Convert Decimal (base 10) to Octal (base 8).");

					int quotient = decimal;

					while(quotient > 0) {

						int remainder = quotient % 8;

						System.out.println(quotient + " ÷ 8 = " + (quotient / 8) + ", remainder " + remainder);

						answer = remainder + answer;

						quotient = quotient / 8;
					}

					System.out.println("Read remainders from bottom to top: " + answer);
				}

				// Decimal to Decimal

				else if(destinationBase == 10) {

					answer = String.valueOf(decimal);
				}

				// Decimal to Hexadecimal

				else if(destinationBase == 16) {

					System.out.println("\nStep 2: Convert Decimal (base 10) to Hexadecimal (base 16).");

					char hex[] = {
							'0','1','2','3',
							'4','5','6','7',
							'8','9','A','B',
							'C','D','E','F'
					};

					int quotient = decimal;

					while(quotient > 0) {

						int remainder = quotient % 16;

						System.out.println(quotient + " ÷ 16 = " + (quotient / 16) + ", remainder " + hex[remainder]);

						answer = hex[remainder] + answer;

						quotient = quotient / 16;
					}

					System.out.println("Read remainders from bottom to top: " + answer);
				}

				System.out.println("\nResult: " + value + " (base " + sourceBase + ") = " + answer + " (base " + destinationBase + ")");
			}

			else if(choice == 2) {

				System.out.println("\nProgram ended.");
			}

			else {

				System.out.println("Error: Invalid menu option.");
			}

		} while(choice != 2);

		sc.close();
	}
}

