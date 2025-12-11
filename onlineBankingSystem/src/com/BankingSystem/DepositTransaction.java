package com.BankingSystem;

public class DepositTransaction extends Transaction {

	public DepositTransaction(double amount) {
		super(amount);
		
	}

	@Override
	public void processTransaction(BankAccount account) {
		account.deposit(amount);
		
	}

}
