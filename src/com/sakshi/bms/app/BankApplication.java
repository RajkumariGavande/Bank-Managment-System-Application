package com.sakshi.bms.app;

import java.util.Scanner;

import com.sakshi.bms.service.RBI;
import com.sakshi.bms.seveiceImp.SBI;

public class BankApplication {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		RBI rbi = new SBI();
		while (true) {
			System.out.println("**********BANK MANAGMENT SYSTEM APPLICATION*************");
			System.out.println("Enter 1.for Create new Account.");
			System.out.println("Enter 2.for View Account details.");
			System.out.println("Enter 3.for Withdraw Money.");
			System.out.println("Enter 4.to Deposite Money.");
			System.out.println("Enter 5.to check Balance.");
			System.out.println("Enter 6.for Exit");
			System.out.println("*******************************************************");

			int ch = sc.nextInt();
			switch (ch) {
			case 1:
				rbi.createAccount();
				break;
			case 2:
				rbi.showDetails();
				break;
			case 3:
				rbi.withdrawMoney();
				break;
			case 4:
				rbi.depositeMoney();
				break;
			case 5:
				rbi.showBalance();
				break;
			case 6:
				System.out.println("Thank you.! please visit next time...");
				System.exit(0);
				break;
			default:
				System.out.println("Wrong Selection...???");
				break;
			}
		}

	}
}
