package bank;

public class manager {
	private String accountNumber;
	private int balance;

	public String getAccountNumber() 
	{
		return accountNumber;
	}

	public String setAccountNumber(String A)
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
		manager acc = new manager();
		acc.setAccountNumber("94030201097095");
		System.out.println("°èÁÂ¹øÈ£: " + acc.getAccountNumber());

	}
}