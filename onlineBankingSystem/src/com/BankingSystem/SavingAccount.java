package com.BankingSystem;

public class SavingAccount extends BankAccount {
	protected double interestRate;

	public SavingAccount(int accountNumber, String holderName, double balance, double interestRate) {
		super(accountNumber, holderName, balance);
		this.interestRate = interestRate;
	}

	public void interestRate() {
		double interest = balance * (interestRate / 100);
		balance += interest;
		System.out.println("Total amount after applying interest");
	}

}
