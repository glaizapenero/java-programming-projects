package com.glaiza.javasystem.console;
import java.util.Scanner;

public class MultiplicationTableGenerator {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter number: "); 
		int N = sc.nextInt(); 
		
		System.out.println("\nMultiplication Table (1 to " + N + ") \n\n");
		
		for (int i = 1; i <= N; i++) { 
		for (int j = 1; j <= N; j++) { 
		System.out.printf( "%2d ",i * j); 
		} 
		System.out.println(); 
		} 
		sc.close(); 
		} 

	}

