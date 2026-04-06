package com.codegnan.app.javaapp25032026.entity;

import java.util.Objects;

public class Account {
	private int account_id;
	private int account_number;
	private String holder_name;
	private String account_type;
	
	public Account() {
		
	}

	public Account(int account_id, int account_number, String holder_name, String account_type) {
		super();
		this.account_id = account_id;
		this.account_number = account_number;
		this.holder_name = holder_name;
		this.account_type = account_type;
	}

	public int getAccount_id() {
		return account_id;
	}

	public void setAccount_id(int account_id) {
		this.account_id = account_id;
	}

	public int getAccount_number() {
		return account_number;
	}

	public void setAccount_number(int account_number) {
		this.account_number = account_number;
	}

	public String getHolder_name() {
		return holder_name;
	}

	public void setHolder_name(String holder_name) {
		this.holder_name = holder_name;
	}

	public String getAccount_type() {
		return account_type;
	}

	public void setAccount_type(String account_type) {
		this.account_type = account_type;
	}

	@Override
	public String toString() {
		return "Account [account_id=" + account_id + ", account_number=" + account_number + ", holder_name="
				+ holder_name + ", account_type=" + account_type + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(account_id, account_number, account_type, holder_name);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Account other = (Account) obj;
		return account_id == other.account_id && account_number == other.account_number
				&& Objects.equals(account_type, other.account_type) && Objects.equals(holder_name, other.holder_name);
	}
	
	
}