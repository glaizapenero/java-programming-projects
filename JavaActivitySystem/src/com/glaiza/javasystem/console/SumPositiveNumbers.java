package com.glaiza.javasystem.console;
import java.util.Scanner;

public class SumPositiveNumbers {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int number;
		int sum = 0;
		
		while(true) {
			System.out.print("Enter a number (0 to stop): ");
			number = sc.nextInt();
			
			if (number == 0) {
				break;
			}
			if (number > 0) {
				sum += number;
			} else {
				System.out.printf("Negative numbers are ignored.");
			}
			
		}
		
		System.out.println("The total sum  is:" + sum);
		
		sc.close();

	}

}
