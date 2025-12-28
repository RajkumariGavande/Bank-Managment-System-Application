package com.sakshi.bms.seveiceImp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

import com.sakshi.bms.config.DBConnecton;
import com.sakshi.bms.model.Account;
import com.sakshi.bms.service.RBI;

public class SBI implements RBI {
	Scanner sc = new Scanner(System.in);
	Connection con = DBConnecton.getConnection();

	@Override
	public void createAccount() {
		Account ac = new Account();
		// Step:3 Write SQL Query
		String insert = "insert into account values(?,?,?,?,?,?,?,?)";
		System.out.println("Enter Account No:");
		ac.setAcno(sc.next());

		System.out.println("Enter Account Holder Name:");
		ac.setName(sc.next() + sc.nextLine());

		System.out.println("Enter Account Holder Address:");
		ac.setAddress(sc.next() + sc.nextLine());

		System.out.println("Enter Mobile Number:");
		ac.setMobileno(sc.next());

		System.out.println("Enter Adhar Card Number:");
		ac.setAdharno(sc.next());

		System.out.println("Enter Pancard Number:");
		ac.setPancard(sc.next());

		System.out.println("Enter Account Holder Gender:");
		ac.setGender(sc.next());

		System.out.println("Enter balance :");
		ac.setBalance(sc.nextDouble());

		// Step:4 create PreparedStatment(I) object
		try {
			PreparedStatement ps = con.prepareStatement(insert);
			ps.setString(1, ac.getAcno());
			ps.setString(2, ac.getName());
			ps.setString(3, ac.getAddress());
			ps.setString(4, ac.getMobileno());
			ps.setString(5, ac.getAdharno());
			ps.setString(6, ac.getPancard());
			ps.setString(7, ac.getGender());
			ps.setDouble(8, ac.getBalance());

			// Step:5 Execute SQL query
			ps.execute();
			System.out.println("Account Created Successfully...!");

		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}

	}

	@Override
	public void showDetails() {
		System.out.println("Enter Account number to view details..");
		int num = sc.nextInt();

		String select = "select*from Account where acno=?";

		try {
			PreparedStatement ps = con.prepareStatement(select);
			ps.setInt(1, num);
			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				System.out.println("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
				System.out.println("Account Number:" + rs.getInt("acno"));
				System.out.println("Account Holder Name:" + rs.getString("name"));
				System.out.println("Account Holder Address:" + rs.getString("address"));
				System.out.println("Account Holder Mobile Number:" + rs.getLong("mobileno"));
				System.out.println("Account Holder Adhar Number:" + rs.getLong("adharno"));
				System.out.println("Account Holder Pancard Number:" + rs.getString("pancard"));
				System.out.println("Account Holder Gender:" + rs.getString("gender"));
				System.out.println("Account Holder Balance:" + rs.getDouble("balance"));
				System.out.println("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
			} else {
				System.out.println("Record Unavailable..");
			}
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}

	}

	@Override
	public void depositeMoney() {
		System.out.println("Enter Account number:");
		int no = sc.nextInt();

		String sql = "select balance from account where acno=" + no + "";

		try {
			Statement stmt = con.createStatement();
			ResultSet rs = stmt.executeQuery(sql);
			if (rs.next()) {
				double ava_balance = rs.getDouble("balance");

				System.out.println("Enter amount to deposite");
				double deposite = sc.nextDouble();

				double c_balance = ava_balance + deposite;

				String update = "update account set balance=? where acno=" + no + "";

				PreparedStatement ps = con.prepareStatement(update);
				ps.setDouble(1, c_balance);

				ps.executeUpdate();
				System.out.println("Deposite Successfully..!");

			}
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}

	}

	@Override
	public void withdrawMoney() {
		System.out.println("Enter Account number");
		int no = sc.nextInt();

		String sql = "select balance from account where acno=" + no + " ";

		try {
			Statement stmt = con.createStatement();
			ResultSet rs = stmt.executeQuery(sql);
			if (rs.next()) {
				double ava_balance = rs.getDouble("balance");

				System.out.println("Enter withdrwal amount");
				double withdraw = sc.nextDouble();

				if (ava_balance > withdraw) {

					double curr_balance = ava_balance - withdraw;

					String update = "update account set balance=? where acno=" + no + "";

					PreparedStatement ps = con.prepareStatement(update);
					ps.setDouble(1, curr_balance);

					ps.executeUpdate();
					System.out.println("Withdraw successfully...!");
				} else {
					System.out.println("Insufficient Balance..");
				}
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void showBalance() {
		System.out.println("Enter Account number to fetch the balance");
		int no = sc.nextInt();

		String sql = "select balance from account where acno=" + no + "";

		try {
			Statement stmt = con.createStatement();
			ResultSet rs = stmt.executeQuery(sql);
			if (rs.next()) {
				double current_balance = rs.getDouble("balance");
				System.out.println("Current Balance:" + current_balance);
			}
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}

	}

}
