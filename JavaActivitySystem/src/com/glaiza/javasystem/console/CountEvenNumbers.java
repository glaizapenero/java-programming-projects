package com.glaiza.javasystem.console;

public class CountEvenNumbers {
	public static void main(String[] args) {
		
		int[] numbers = {10, 21, 32, 43, 54};
		int evenCount = 0;
		for (int nums: numbers) {
			
			// Check if the number is even
			if (nums %2 == 0) {
				evenCount++;
				
			}
		}
		
		System.out.println("There are " + evenCount + " even the numbers in the array.");
	}

}
