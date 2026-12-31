package com.glaiza.javasystem.console;
import java.util.Scanner;

public class MultiplicationTable {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the number: ");
		int num = sc.nextInt();
		
		System.out.println("...");
		
		for (int n = 1; n <= 10; n++) {
			System.out.printf("%d x %d = %d\n", n, num, num * n); 
			sc.close(); 
			
		}
		
		// TODO Auto-generated method stub

	}

}
