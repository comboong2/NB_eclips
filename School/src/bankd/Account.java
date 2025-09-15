package bankd;

abstract class Account implements IAccount {
	private static int lastNumber=0;
	protected int accountNumber;
	protected int balance;
	private int number;
	private String owner;

   Account(String name, int amount) {
		number = nextAccountNumber();
		owner = name;
		balance = amount;
   	}


	private static int nextAccountNumber() {  
		return ++lastNumber; 
	}
	Account( int number, int amount )  {
		accountNumber = number;
		balance = amount;
	}

	public int 	getAccountNumber() 	{ return accountNumber; } 
	public int 	getBalance() 		{ return balance; }
	public void 	deposit( int amount ){ balance += amount; }
	public abstract boolean withdraw(int amount );
}