package com.glaiza.javasystem.filehandling;
import java.io.File; 
import java.io.FileWriter; 
import java.util.Scanner; 

public class DateNoteRecorder { 
	public static void main(String[] args) { 
		File file = new File("date_note.txt"); 
		Scanner sc = new Scanner(System.in); 

		try { 
			if (!file.exists()) { 
				file.createNewFile(); 
				System.out.println("File Created!"); 
			} 
		} catch (Exception e) { 
			// TODO: handle exception 
			System.out.println("error: " + e); 
		} 


		while (true) { 
			System.out.print("Enter the name of person you want to date(x to exit): "); 
			String name = sc.nextLine(); 


			if (name.equalsIgnoreCase("x")) 
				break; 


			try { 
				FileWriter writer = new FileWriter(file, true); 
				writer.write(name + "\n"); 
				writer.close(); 
			} catch (Exception e) { 
				// TODO: handle exception 
				System.out.println("error: " + e); 
			} 

		} 

		try { 
			Scanner output = new Scanner(file); 
			while (output.hasNextLine()) { 
				System.out.println(output.nextLine()); 
			} 
		} catch (Exception e) { 
			// TODO: handle exception 
			System.out.println("error: " + e); 
		} 
	} 
} 
