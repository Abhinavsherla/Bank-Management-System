package com.BankingSystem;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Bank bank = new Bank(5);
		int choice;
		do {
			System.out.println("\n========== BANK MANAGEMENT SYSTEM ==========");
			System.out.println("1. Create Account");
			System.out.println("2. Display All Accounts");
			System.out.println("3. Search Account");
			System.out.println("4. Deposit Money");
			System.out.println("5. Withdraw Money");
			System.out.println("6. Delete Account");
			System.out.println("7. Exit");
			System.out.print("Enter your choice: ");
			choice = sc.nextInt();

			switch (choice) {
			case 1:
				System.out.println("Enter Account Number");
				int accNo = sc.nextInt();
				sc.nextLine();
				System.out.println("Enter AccountHolder name");
				String accHolderName = sc.nextLine();
				System.out.println("Deposit initial amount into the account ");
				double balance = sc.nextDouble();
				BankAccount acc = new BankAccount(accNo, accHolderName, balance);
				bank.addAccount(acc);
				break;
			case 2:
				bank.displayAllAccounts();
				break;
			case 3:
				System.out.println("Enter Account Number to search :");
				int searchAccno = sc.nextInt();
				BankAccount fndacc = bank.findAccount(searchAccno);
				if (fndacc != null) {
					System.out.println("Account Found");
					System.out.println("Account No : " + fndacc.getAccountNumber());
					System.out.println("Holder name :" + fndacc.getHolderName());
					System.out.println("Balance : " + fndacc.getBalance());
				} else {
					System.out.println("Account not Found");
				}
				break;
			case 4:
				System.out.println("Enter Account Number to credit ");
				int accno = sc.nextInt();
				BankAccount dipacc = bank.findAccount(accno);
				if (dipacc != null) {
					System.out.println("Enter amount to deposit");
					double amount = sc.nextDouble();
					dipacc.deposit(amount);

				} else {
					System.out.println("Account doesn't exists");
				}

				break;
			case 5:
				System.out.println("Enter Account Number to debit");
				int Accno = sc.nextInt();
				BankAccount withacc = bank.findAccount(Accno);
				if (withacc != null) {
					System.out.println("Enter amount to withdraw");
					double amount = sc.nextDouble();
					withacc.withDraw(amount);

				} else {
					System.out.println("Account doesn't exists");
				}
				break;

			case 6:
				System.out.println("Enter Account Number to delete");
				int delno = sc.nextInt();
				bank.deleteAccount(delno);
				break;
			case 7:
				System.out.println("Thank you for using XYZ Bank");
				System.out.println("Please visit again");
				break;
			default:
				System.out.println("Invalid choice !, Please Enter valid choice ");
			}
		} while (choice != 7);
sc.close();
	}

}
