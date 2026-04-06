package com.codegnan.app.javaapp25032026.program;

import com.codegnan.app.javaapp25032026.dao.AccountDao;
import com.codegnan.app.javaapp25032026.dao.AccountDaoImplements;
import com.codegnan.app.javaapp25032026.entity.Account;
import com.codegnan.app.javaapp25032026.entity.Kyc;

public class MainProgram {
	public static void main(String[] args) {
		System.out.println("Program started");
		
		Account account= new Account();
		account.setAccount_id(101);
		account.setAccount_number(1000001);
		account.setHolder_name("akshay babu");
		account.setAccount_type("Savings");
		
		Kyc kyc = new Kyc();
		kyc.setAadhar_number("929081450100");
		kyc.setPan_number("ABCDE1111Z");
		
		AccountDao accountDao = new AccountDaoImplements();
		System.out.println("Before calling saveAccount");
		boolean isSaved = accountDao.saveAccount(account, kyc);
		
		if(isSaved) {
			System.out.println("account is created successfully");
		}else {
			System.out.println("error saving in account");
		}
	}
} 