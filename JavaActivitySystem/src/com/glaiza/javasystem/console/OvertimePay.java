package com.glaiza.javasystem.console;

import java.util.Scanner;

public class OvertimePay {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		String name;
		double hours, rate, overtime, totalPay1, totalPay;
		
		System.out.print("Enter Employee Name: ");
		name = sc.nextLine();
		
		System.out.print("Enter Hours Worked: ");
		hours = sc.nextDouble();
		
		System.out.print("Enter Hourly Rate: ");
		rate = sc.nextDouble();
		
		totalPay1 = hours * rate;
		overtime = (hours - 40) * rate * 1.5;
		totalPay = totalPay1 + overtime;
		if (hours<=40) {
			System.out.printf("Total Pay %.2f", totalPay);
		}else if(hours > 40) {
			System.out.printf("Total Pay %.2f", totalPay + overtime);
			if (totalPay>20000) {
				System.out.println("\n------------------------------------");
				System.out.printf("\nEmployee: %s", name);
				System.out.printf("\nHours Worked: %.2f", hours);
				System.out.printf("\nHourly Rate: %.2f", rate);
				System.out.printf("\nTotal Pay: %.2f", totalPay);
				System.out.println("\nYou've earned a bonus! Great job!");
			}
			else {
				System.out.println("\n------------------------------------");
				System.out.printf("\nEmployee: %s", name);
				System.out.printf("\nHours Worked: %.2f", hours);
				System.out.printf("\nHourly Rate: %.2f", rate);
				System.out.printf("\nTotal Pay: %.2f", totalPay);
				System.out.println("\nKeep it up and aim for a bonus next time");
			}
		}
		
		sc.close();
	}
}
