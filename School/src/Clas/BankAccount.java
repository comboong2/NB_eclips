package Clas;

public class BankAccount {
	private int accountNumber;
	private String owner;
	private int balance;
	
	public int getAccountNumber() {return accountNumber;}
	public int setAccountNumber(int A) {return accountNumber=A;}
	public String getOwner() {return owner;}
	public String setOwner(String O) {return owner=O;}
	public int getBalance() {return balance;}
	public int setBalance(int B) {return balance=B;}
	public int deposit(int D) {return balance+=D;}
	public int withdraw(int W) {return balance-=W;}
	
}
