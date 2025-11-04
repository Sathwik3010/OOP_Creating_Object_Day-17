package com.codegnan.oopprograms;

import java.util.Scanner;

public class BankAccount {
	private String accountHolder;
	private long accountNumber;
	private double balance; 
	
	public void createAccount() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter account holder name: ");
		accountHolder = sc.nextLine();
		System.out.println("Enter account number: ");
		accountNumber = sc.nextLong();
		System.out.println("Enter initial balance: ");
		balance = sc.nextDouble();
		System.out.println("Account created successfully for " + accountHolder + "\n");
//		sc.close();

	}
	
	public void deposit(double amount) {
		if(amount >0) {
			balance += amount;
			System.out.println("Deposited: " + amount + " | New Balance: " + balance);
		} else {
			System.out.println("Deposit amount must be positive.");
		}
	}
	
	public void withdraw(double amount) {
		if(amount>0 && amount<=balance) {
			balance -= amount;
			System.out.println(" Withdrawn: " + amount + " | Remaining Balance: " + balance);
		} else if(amount > balance) {
			System.out.println(" Insufficient balance!");
		} else {
			System.out.println("Invalid withdrawal amount.");
		}
	}
	
	public void displayAccountInfo() {
			System.out.println("👤 Account Holder: " + accountHolder);
	        System.out.println("🏦 Account Number: " + accountNumber);
	        System.out.println("💳 Balance: " + balance);
	        System.out.println("----------------------------------");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
