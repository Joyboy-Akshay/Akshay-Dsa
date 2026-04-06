package com.codegnan.practise.program;

import com.codegnan.practise.operations.Balance;
import com.codegnan.practise.thread.DepositThread;
import com.codegnan.practise.thread.WithdrawThread;

public class MainProgram {
	
	public static void main(String[] args) {
		Balance balance=new Balance();
		 
		 
		WithdrawThread thread= new WithdrawThread(11000, balance);
		DepositThread thread2= new DepositThread(1000, balance);
		thread.start();		
		thread2.start();
	}
}
