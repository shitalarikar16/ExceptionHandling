package com.velocity.custom.exception;

public class Account {

	private int balance = 5000; // updated balance 2000

	// Design method which return balance to that method
	public int getBalance() {
		return balance;//5000 value is return to getBalance() method
		//2000 value is return to getBalance() method
	}

	// Design method as getWithdraw() which takes input as amount
	public void getWithdraw(int amount) { // 3000 , 7000
		if (amount > balance) { //3000>5000 - condition false
			//7000>5000- condition is true
			throw new InsufficientFundException("Insufficient Fund in your account");
		}
		balance = balance - amount; //5000-3000
	}
}
