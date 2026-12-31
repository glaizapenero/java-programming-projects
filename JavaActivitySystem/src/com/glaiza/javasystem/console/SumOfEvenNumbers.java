package com.glaiza.javasystem.console;
import java.util.Scanner;

public class SumOfEvenNumbers {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter a number: "); 
		int N = sc.nextInt(); 
		int sum = 0; 
		int i = 1; 
		while (i <= N) { 
		if (i % 2 == 0) { 
		sum += i; 
		} 
		i++; 
		} 
		System.out.printf("Sum of even numbers from 1 to %d is: %d", N, sum); 
		sc.close(); 
		} 
		

	}


