package bank1;

public class TestOfAccount {

	public static void main(String... args) {

		Account account1, account2;

		// Account 객체 생성
		account1 = new Account();	account1.showAccount();
		account2 = new Account(100);	account2.showAccount();
		System.out.println();

		// 메시지 전송
		account1.deposit(10000);	 
		account1.showAccount(); // account1의 상태(balance) 변경됨
		account2.showAccount(); // account2는 영향 받지 않음 (상태 불변)
		System.out.println();

		account1.deposit(20000);	account1.showAccount();
		account1.withdraw(15000);	account1.showAccount();
		System.out.println();

		account2.deposit(5000);	account2.showAccount();
		account2.withdraw(10000);	account2.showAccount();
		System.out.println();
	}

}