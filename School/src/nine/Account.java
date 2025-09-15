package nine;

import java.util.Date;

public class Account {
	private int id = 0;
	private double balance = 0;
	private double annualInterestRate = 0;
	private Date dateCreated;

	Account() {
		dateCreated = new Date();
	}

	Account(int Id, double Balance) {
		this();
		id = Id;
		balance = Balance;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public double getAnnualInterestRate() {
		return annualInterestRate;
	}

	public void setAnnualInterestRate(double annualInterestRate) {
		this.annualInterestRate = annualInterestRate / 100;
	}

	public String getDateCreated() {
		return dateCreated.toString();
	}

	double getMonthlyInterest() {
		return balance * annualInterestRate / 12;
	}

	void withdraw(double W) {
		balance += W;
	}

	void deposit(double D) {
		balance -= D;
	}

	public static void main(String[] args) {
		Account ac = new Account(1122, 20000);
		ac.setAnnualInterestRate(4.5);
		System.out.println("잔액: " + ac.getBalance());
		System.out.println("월 이자: " + ac.getMonthlyInterest());
		System.out.println("생성 날짜: " + ac.getDateCreated());
		ac.deposit(2500);
		System.out.println("2500 입금 후 금액: " + ac.getBalance());
		ac.withdraw(3000);
		System.out.println("3000 인출 후 금액: " + ac.getBalance());

	}

}
