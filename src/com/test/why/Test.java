package com.test.why;

public class Test {
	public static void main(String[] args) {

		System.out.println("this is first line");
		System.out.println("this is second line");
		System.out.println("this is third line");
		try {
			int a = 25 / 0; // abnormal condition
		} catch (Exception e) {
			//Exception e=new ArithmeticException();
			System.out.println("inside catch>>"+e);
		}
		// we are diving 25 number by zero
		System.out.println("this is fourth line");
		System.out.println("this is fifth line");
	}

}
