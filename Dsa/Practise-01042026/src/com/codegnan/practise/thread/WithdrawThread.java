package com.codegnan.practise.thread;

import com.codegnan.practise.operations.Balance;

public class WithdrawThread extends Thread {
	int withdrawlAmount;
	int depositAmount;
	Balance balance;
	
	
	public WithdrawThread(int withdrawlAmount, Balance balance) {
		
		this.withdrawlAmount = withdrawlAmount;
		this.balance = balance;
	}


	@Override
	public void run() {
		System.out.println(balance.withDrawl(withdrawlAmount));
		
	}
	
	
}
