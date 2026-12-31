package com.glaiza.javasystem.console;

import java.util.Scanner;

public class App {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int choice;

		while (true) {

			System.out.println("\nNUMBER SYSTEM CONVERSION LEARNING TOOL");
			System.out.println("Laboratory Examination 2: Menu-Driven Number System Conversion Program");
			System.out.println("MENU");
			System.out.println("1. Convert a number");
			System.out.println("2. Exit");
			System.out.print("Choose an option: ");

			choice = sc.nextInt();

			if (choice == 2) {
				System.out.println("Program ended.");
				break;
			}

			if (choice != 1) {
				System.out.println("Invalid menu choice.");
				continue;
			}

			System.out.print("Enter value to convert: ");
			String value = sc.next();

			System.out.print("Enter source base (2, 8, 10, 16): ");
			int sourceBase = sc.nextInt();

			System.out.print("Enter destination base (2, 8, 10, 16): ");
			int destBase = sc.nextInt();

			if (!isValidBase(sourceBase) || !isValidBase(destBase)) {
				System.out.println("Error: Unsupported number system.");
				continue;
			}

			if (sourceBase == destBase) {
				System.out.println("No conversion needed: same number system.");
				continue;
			}

			try {

				int decimal = toDecimalWithSteps(value, sourceBase);

				System.out.println("\nDecimal value: " + decimal);
				String result = fromDecimalWithSteps(decimal, destBase);

				System.out.println("Result: " + value + " (base " + sourceBase + ") = " + result + " (base " + destBase + ")");

			} catch (Exception e) {
				System.out.println("Error: Invalid input for base " + sourceBase);
			}
		}

		sc.close();
	}


	public static boolean isValidBase(int base) {
		return base == 2 || base == 8 || base == 10 || base == 16;
	}

	public static int toDecimalWithSteps(String value, int base) {

		System.out.println("\nConverting " + value + " to Decimal (base 10):");

		int decimal = 0;
		int power = value.length() - 1;

		for (int i = 0; i < value.length(); i++) {

			char c = value.charAt(i);
			int digit;

			if (Character.isDigit(c)) {
				digit = c - '0';
			} else {
				digit = Character.toUpperCase(c) - 'A' + 10;
			}

			if (digit >= base) {
				throw new IllegalArgumentException();
			}

			int contribution = digit * (int) Math.pow(base, power);

			System.out.println("Step " + (i + 1) + ": " + digit + " × " + base + "^" + power + " = " + contribution);

			decimal += contribution;
			power--;
		}

		System.out.println("Sum = " + decimal);

		return decimal;
	}

	public static String fromDecimalWithSteps(int decimal, int base) {

		System.out.println("\nConverting Decimal (" + decimal + ") to base " + base + ":");

		if (decimal == 0) return "0";

		StringBuilder sb = new StringBuilder();
		int step = 1;

		while (decimal > 0) {

			int quotient = decimal / base;
			int remainder = decimal % base;

			System.out.println("Step " + step + ": " + decimal + " ÷ " + base +
					" = " + quotient + ", remainder " + remainder);

			if (remainder < 10) {
				sb.append(remainder);
			} else {
				sb.append((char) ('A' + (remainder - 10)));
			}

			decimal = quotient;
			step++;
		}

		String result = sb.reverse().toString();

		System.out.println("Read remainders from bottom to top: " + result);

		return result;
	}
}