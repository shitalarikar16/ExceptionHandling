package com.velocity.custom.exception;

public class TestMain {

	public static void main(String[] args) {

		Account account = new Account();
		int currentBalance = account.getBalance(); 
		//currentBalance contain 5000
		System.out.println("Current Balance is>>" + currentBalance);
		account.getWithdraw(7000); //method calling
		int updatedBalance = account.getBalance();
		//updatedBalance contain 2000
		System.out.println("Updated Balance is>>" + updatedBalance);
	}

}
