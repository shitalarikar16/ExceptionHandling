package com.input.output;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

//Program for input stream - read file
public class FileInputDemo {

	public static void main(String[] args) throws IOException {

		//fis, scanner these are connection resource
		//int a; declaration
		//a=25; initialization
		FileInputStream fis=null;
		Scanner scanner=null;
		try {
			// Step-1- create object of FileInputStream and pass file name 
			 fis = new FileInputStream("C:\\Users\\HP\\OneDrive\\Desktop\\Test.txt");
			// Step-2- create object of scanner class and pass fileinputstream object
			 scanner=new Scanner(fis); //scanner contain I am software engineer
			// Step-3-while loop
			while(scanner.hasNextLine()) {
				//hasNextLine() - used to check whether data is present or not
				//nextLine() - used to get current content
				System.out.println(scanner.nextLine());
			}
			scanner.close();
			
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		finally {
			fis.close();
			scanner.close();
		}
	}
}
