package com.glaiza.javasystem.console;
import java.util.Scanner;

public class GradeEvaluator {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int grade;
		  System.out.print("Enter you grade: "); 
		  grade = sc.nextInt(); 
		  
		  if (grade>=90 && grade<100) { 
		   System.out.println("Your grade is: A"); 
		   System.out.println("Remark: Excellent!"); 
		   
		  }else if(grade>=80 && grade<90){ 
		   System.out.println("Your grade is: B"); 
		   System.out.println("Remark: Excellent!"); 
		   
		  }else if(grade>=70 && grade<80){ 
		   System.out.println("Your grade is: C"); 
		   System.out.println("Remark: Good job, but you can improve."); 
		   
		  }else if(grade>=60 && grade<70){ 
		   System.out.println("Your grade is: D"); 
		   System.out.println("Remark: Needs more effort."); 
		   
		  }else if(grade<60) { 
		   System.out.println("Your grade is: F"); 
		   System.out.println("Remark: Failed. Please study harder."); 
		  } 
		  else { 
		   System.out.println("Pauso"); 
		  } 
		  sc.close(); 
		 } 
		}