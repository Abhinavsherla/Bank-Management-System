package com.BankingSystem;

public class BankAccount {

	protected int accountNumber;
	protected String holderName;
	protected double balance;

	public BankAccount(int accountNumber, String holderName, double balance) {
		super();
		this.accountNumber = accountNumber;
		this.holderName = holderName;
		this.balance = balance;
	}

	public double display(double amount) {
		return balance;
	}

	public void deposit(double amount) {
		balance += amount;
		System.out.println("Amount  creditted successfully");
		System.out.println("Totl balance : " + balance);
	}

	public void withDraw(double amount) {
		if (balance >= amount) {
			balance -= amount;
			System.out.println("Amount debitted successfully");
			System.out.println("Totl balance : " + balance);
		} else {
			System.out.println("Insufficient balance");
		}

	}

	public int getAccountNumber() {
		return accountNumber;
	}

	public String getHolderName() {
		return holderName;
	}

	public double getBalance() {
		return balance;
	}
}
