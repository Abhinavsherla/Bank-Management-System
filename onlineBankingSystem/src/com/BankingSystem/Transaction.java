package com.BankingSystem;

public abstract class Transaction {

	protected double amount;
	public Transaction(double amount) {
		this.amount=amount;
	}
	public abstract void processTransaction(BankAccount account);

}
