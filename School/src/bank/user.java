package bank;

public class user {
	private int accountNumber;
	private int balance;

	public int getAccountNumber() 
	{
		return accountNumber;
	}

	public int setAccountNumber(int A) 
	{
		return accountNumber = A;
	}

	public int getBalance() 
	{
		return balance;
	}

	public int setBalance(int B) 
	{
		return balance = B;
	}

	public static void main(String[] args) {
		user acc = new user();
		acc.setBalance(10000);
		System.out.println("ÀÜ°í: " + acc.getBalance() + "¿ø");
	}

}
