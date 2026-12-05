package com.example.finallys;

public class Student {

	public static void main(String[] args) {

		try {
			int a = 25 / 0;
		} catch (Exception e) {
			System.out.println("Inside catch block>>>" + e);
		} finally {
			System.out.println("Inside finally block");
		}
	}

}
