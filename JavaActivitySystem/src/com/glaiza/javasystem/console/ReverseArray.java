package com.glaiza.javasystem.console;

public class ReverseArray {
	public static void main(String[] args) {
		int[] nums = {1, 2, 3, 4, 5};
		
		// Print original array
		System.out.print("Original array");
		for (int n : nums) { 
			System.out.print(n + " "); 
			} 
			System.out.println(); 
			// Print reversed array 
			System.out.print("Reversed array: "); 
			for (int i = nums.length - 1; i >= 0; i--) { 
				System.out.print(nums[i] + " "); 
			} 
		} 
	}