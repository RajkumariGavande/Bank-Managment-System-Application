package com.sakshi.bms.model;

public class Account {

	private String acno;
	private String name;
	private String address;
	private String mobileno;
	private String adharno;
	private String pancard;
	private String gender;
	private double balance;

	public String getAcno() {
		return acno;
	}

	public void setAcno(String acno) {
		if (acno.length() <= 12) {
			this.acno = acno;
		} else {
			System.out.println("Account number contains 12 digit only!");
		}
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getMobileno() {
		return mobileno;
	}

	public void setMobileno(String mobileno) {
		if (mobileno.length() == 10) {
			this.mobileno = mobileno;
		} else {
			System.out.println("Mobile number must br 10 digit only");
		}
	}

	public String getAdharno() {
		return adharno;
	}

	public void setAdharno(String adharno) {
		if (adharno.length() == 12) {
			this.adharno = adharno;
		} else {
			System.out.println("Adhar number must be 12 digit only");
		}
	}

	public String getPancard() {

		return pancard;
	}

	public void setPancard(String pancard) {
		if (pancard.length() == 12) {

			this.pancard = pancard;
		} else {
			System.out.println("Pancard must be 12 digit number");
		}
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

}
