package com.glaiza.javasystem.console;
import java.util.Scanner;

public class CountToTen {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter a number: ");
		int num = sc.nextInt();
		
		for (int i = 1; i <= num; i++) {
			System.out.println("" + i);
			
		}
		
		// TODO Auto-generated method stub

	}

}
