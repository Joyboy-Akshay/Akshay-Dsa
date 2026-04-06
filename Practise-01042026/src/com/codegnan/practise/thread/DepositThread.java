package com.codegnan.practise.thread;

import com.codegnan.practise.operations.Balance;

public class DepositThread extends Thread {
	 
	int depositAmount;
	Balance balance;

	public DepositThread( int depositAmount, Balance balance) {
		super();
		this.depositAmount = depositAmount;
		this.balance = balance;
	}
	
	@Override
	public void run() {
		System.out.println(balance.deposit(depositAmount));
		
	}
	
	
}
