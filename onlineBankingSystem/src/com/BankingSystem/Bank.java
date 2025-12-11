package com.BankingSystem;

public class Bank {

	private BankAccount[] account;
	private int count;

	public Bank(int size) {
		account = new BankAccount[size];
		count = 0;
	}

	public void addAccount(BankAccount acc) {
		if (count < account.length) {
			account[count] = acc;
			count++;
			System.out.println("Account is Created Successfully");
		} else {
			System.out.println("Account is not created ");
		}

	}

	public void displayAllAccounts() {
		System.out.println("***********Account List**********");
		for (int i = 0; i < count; i++) {
			if(count==0) {
				System.out.println("NO account is available");
			}
			BankAccount acc = account[i];
			System.out.println(acc.getAccountNumber() + " || " + acc.getHolderName() + " || " + acc.getBalance());
		}
	}

	public void deleteAccount(int accountNumber) {
		for (int i = 0; i < count; i++) {
			if (account[i].getAccountNumber() == accountNumber) {
				for (int j = i; j < count - 1; j++) {
					account[j] = account[j + 1];
				}
				account[count - 1] = null;
				count--;
				System.out.println("Account Deactivated Successfully");
			}

		}
	}

	BankAccount findAccount(int accountNumber) {
		for (int i = 0; i < count; i++) {
			if (account[i].getAccountNumber() == accountNumber) {
				return account[i];
			}
		}
		return null;

	}
}
