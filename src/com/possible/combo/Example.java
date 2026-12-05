package com.possible.combo;

public class Example {
	public static void main(String[] args) {

		/*
		 * can we write only try block ? no try {
		 * 
		 * }
		 */

		/*can we write try with catch block ? yes
		 * try {

		} catch (Exception e) {
		
		}*/
		
		/*
		 * can we write try with finally block- yes
		 * 	try {
			
		}finally {
			
		}
		 */
		
		/*
		 * can we write try catch finally together ? yes
		 * try {
			
		}catch(Exception e) {
			
		}finally {
			
		}
		
		//can we write try with multiple catch block (super to sub) ?
		 
		
		 */
		/*Unreachable catch block for ArithmeticException. 
		It is already handled by the catch block for Exception*/
		/*try {
			
		}catch(Exception e) {
			
		}catch(ArithmeticException e1) {
			
		}*/
		
		//can we write try with multiple catch block (sub to super) ?
		/*try {
		
		}catch(ArithmeticException e) {
			
		}catch(Exception e1) {
			
		}*/
	
	}

}
