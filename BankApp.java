package com.codegnan.oopprograms;

public class BankApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BankAccount acc1 = new BankAccount();
		BankAccount acc2 = new BankAccount();
		
        System.out.println("=== Create Account 1 ===");
		acc1.createAccount();
		
        System.out.println("=== Create Account 2 ===");
		acc2.createAccount();

		acc1.deposit(5000);
		acc1.withdraw(2000);
		acc1.displayAccountInfo();
		
		acc2.deposit(50000);
		acc2.withdraw(25000);
		acc2.displayAccountInfo();
	}

}
