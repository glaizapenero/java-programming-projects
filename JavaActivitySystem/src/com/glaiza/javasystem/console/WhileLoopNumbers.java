package com.glaiza.javasystem.console;
import java.util.Scanner;

public class WhileLoopNumbers {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter a number: ");
		int num = sc.nextInt();
		
		System.out.println("Counting from 1 to" + num + ":");
		int count = 1;
		while(count <= num) {
			System.out.println(count);
			count++;
			
		}
		
		sc.close();
	}

}
