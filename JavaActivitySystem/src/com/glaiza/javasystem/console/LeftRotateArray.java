package com.glaiza.javasystem.console;

public class LeftRotateArray {
	private int[] arr;
	
	 
	 // Constructor to initialize the array 
	 public LeftRotateArray(int[] arr) { 
	  this.arr = arr; 
	 } 
	 // Method to left rotate the array by 1 
	 public void rotateLeftByOne() { 
		 int first = arr[0]; // store the first element 
		 for (int i = 0; i < arr.length - 1; i++) { 
			 arr[i] = arr[i + 1]; 
	  } 
	  arr[arr.length - 1] = first; // move first element to the end 
	 } 
	 // Method to print the array with a message 
	 public void printArray(String message) { 
		 System.out.print(message); 
		 for (int n : arr) { 
			 System.out.print(n + " "); 
	  } 
	  System.out.println(); 
	 } 
	 // Main method to test 
	 public static void main(String[] args) { 
		 int[] nums = {1, 2, 3, 4, 5}; 
		 LeftRotateArray array = new LeftRotateArray(nums); 
		 array.printArray("Original array: "); 
		 array.rotateLeftByOne(); 
		 array.printArray("After left rotation: "); 
	 } 
	} 


