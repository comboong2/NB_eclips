package bank_application;

public class Account {
	private static int lastNumber=0;

	private int number;
	private int balance; 
	private String owner;

   	Account(String name, int amount) {
		number = nextAccountNumber();
		owner = name;
		balance = amount;
   	}

	private static int nextAccountNumber() {  
		return ++lastNumber; 
	}
	public int getBalance() { 
		return balance; 
	}

   	public void deposit(int amount) { 
		balance += amount; 
	}

   	public boolean withdraw(long amount) {
		if (amount <= balance) {
			balance-=amount;
			return true;
		} else {
			return false;
		}
	}
	
	private static long 마지막계좌번호=0L;

	private long 계좌번호;
	private long 잔고; 
	private String 예금주;

   	Account(String 예금주, long 예금액) {
		계좌번호 = nextAccountNumber();
		this.예금주 = 예금주;
		잔고 = 예금액;
   	}
	public void showAccount()	{
		System.out.printf("%10d%10s%10d%n", 계좌번호, 예금주, 잔고);
	}

}
