package com.codegnan.practise.operations;

public class Balance {
	private int availableBalance=10000;
	public synchronized int withDrawl(int withdrawlAmount) {

		if (withdrawlAmount > availableBalance) {
			try {
				System.out.println("enter within balance amount");
				wait();
			}catch (InterruptedException ex) {
				
			}
			
		}
		availableBalance=availableBalance - withdrawlAmount;
		return availableBalance;
	}

	public synchronized int deposit(int depositAmount) {
		
		availableBalance= availableBalance + depositAmount;
		notifyAll();
		return availableBalance;
	}
}
