package com.input.output;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class FileOutputDemo {

	public static void main(String[] args) throws IOException {

		// Step-1- Storing data into one variable
		String s = "this is java backend development batch";
		// Step-2- create object of FileOutputStream and pass file name
		try {
			FileOutputStream fos = new FileOutputStream("C:\\Users\\HP\\OneDrive\\Desktop\\Test.txt");
			// Step-3-use getBytes() method
			byte[] b = s.getBytes();
			// Step-4- use write() method
			fos.write(b);
			// Step-5-
			System.out.println("File written succesfully");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}

	}
}
