package com.BankingSystem;

public class CurrentAccount extends BankAccount {
	private double miniBalance = 5000;

	public CurrentAccount(int accountNumber, String holderName, double balance) {
		super(accountNumber, holderName, balance);

	}

	@Override
	public void withDraw(double amount) {
		if (balance - amount < miniBalance) {
			System.out.println("Can't withdraw ! Minimum Balance should be maintained ");
		} else {
			super.withDraw(amount);
		}
	}

}
