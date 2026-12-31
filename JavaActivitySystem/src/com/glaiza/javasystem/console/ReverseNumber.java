package com.glaiza.javasystem.console;
import java.util.Scanner;

public class ReverseNumber {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		String num;
		
		System.out.print("Enter a number: ");
		num = sc.nextLine();
		
		String reversed = "";
		int index = num.length() - 1;
		
		while(index >= 0) {
			reversed = reversed + num.charAt(index);
			index--;
			
		}
		
		System.err.println("Reversed number: " + reversed);
		
		sc.close();
		
		
		
	}
}
