package bank1;

public class Account {

	private long accountNumber;
	private long balance;
	private static long lastAccountNumber = 0;

	private static long makeAccountNumber() {
		return ++lastAccountNumber;
	}

	{accountNumber = makeAccountNumber();}
	public Account() {
		accountNumber = makeAccountNumber();
	}

	public Account(long amount) {
		balance = amount;
	}


	public long getAccountNumber() {
		return accountNumber;
	}

	public long getBalance() {
		return balance;
	}

	public void deposit(long amount) {
		balance += amount;
	}

	public void withdraw(long amount) {
		if (balance >= amount)
			balance -= amount;
		else
			System.out.println("\t\t 잔고가 부족합니다.");
	}

	public void showAccount() {
		System.out.printf("Number: %10d, Balance: %10d\n", accountNumber, balance);
	}

}
