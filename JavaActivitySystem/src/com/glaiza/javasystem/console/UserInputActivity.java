package com.glaiza.javasystem.console;
import java.util.Scanner;

public class UserInputActivity {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter your name: ");
		String name = sc.nextLine();
		
		System.out.print("Enter your age: ");
		int age = sc.nextInt();
		
		System.out.print("Enter your GPA: ");
		double gpa = sc.nextDouble();
		
		System.out.print("Enter your gender (M/F): ");
		char gender = sc.next().charAt(0);
		sc.nextLine();
		
		System.out.println("--- User Information ---");
		System.out.println("Name: " + name);
		System.out.println("Age: " + age);
		System.out.println("GPA: " + gpa);
		System.out.println("Gender: " + gender);
		

	}

}
