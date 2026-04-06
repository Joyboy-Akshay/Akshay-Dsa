package com.codegnan.app.javaapp25032026.entity;

import java.util.Objects;

public class Kyc {
	private int account_id;
	private String pan_number;
	private String aadhar_number;
	
	public Kyc() {
		// TODO Auto-generated constructor stub
	}

	public Kyc(int account_id, String pan_number, String aadhar_number) {
		super();
		this.account_id = account_id;
		this.pan_number = pan_number;
		this.aadhar_number = aadhar_number;
	}

	public int getAccount_id() {
		return account_id;
	}

	public void setAccount_id(int account_id) {
		this.account_id = account_id;
	}

	public String getPan_number() {
		return pan_number;
	}

	public void setPan_number(String pan_number) {
		this.pan_number = pan_number;
	}

	public String getAadhar_number() {
		return aadhar_number;
	}

	public void setAadhar_number(String aadhar_number) {
		this.aadhar_number = aadhar_number;
	}

	@Override
	public String toString() {
		return "Kyc [account_id=" + account_id + ", pan_number=" + pan_number + ", aadhar_number=" + aadhar_number
				+ "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(aadhar_number, account_id, pan_number);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Kyc other = (Kyc) obj;
		return Objects.equals(aadhar_number, other.aadhar_number) && account_id == other.account_id
				&& Objects.equals(pan_number, other.pan_number);
	}
	
	
	
	
}