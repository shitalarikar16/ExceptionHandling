package com.input.output;
import java.io.*;
public class CheckedException {

	public static void main(String[] args) {
		try {
		FileReader fr = new FileReader("file.txt");
		}catch(IOException e)
		{
			System.out.println("\"Exception handled\"");
		}
	}

}
