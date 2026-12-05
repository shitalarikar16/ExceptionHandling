package com.example.finallys;

public class Student3 {
	
	public static void main(String[] args) {

		try {
			System.out.println("inside try block>>");
			System.exit(0); //Terminates the currently running Java Virtual Machine
		} catch (Exception e) {
			System.out.println("Inside catch block>>>" + e);
			//System.exit(0);
		} finally {
			System.out.println("Inside finally block");
		}
	}

}
