package com.glaiza.javasystem.console;

public class LargestElement {
	public static void main(String[] args) { 
		   
		  int[] nums = {12, 34, 54, 2, 33}; 
		  // Print the array 
		  System.out.print("{"); 
		  for (int i = 0; i < nums.length; i++) { 
		  System.out.print(nums[i]); 
		   if (i < nums.length - 1) { 
		   System.out.print(", "); 
		   } 
		  } 
		  System.out.println("}"); 
		  // Find the largest number 
		  int largest = nums[0]; 
		  for (int n : nums) { 
		   if (n > largest) { 
		    largest = n; 
		   } 
		  } 
		  // Output the largest number 
		  System.out.println("\nThe largest number is: " + largest); 
		 } 
		}

