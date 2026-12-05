package com.example.finallys;

public class Student2 {

	public static void main(String[] args) {

		try {
			System.out.println("inside try block>>");
		} catch (Exception e) {
			System.out.println("Inside catch block>>>" + e);
		} finally {
			System.out.println("Inside finally block");
		}
		System.out.println("hello");
	}
}
