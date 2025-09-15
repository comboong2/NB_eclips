package bankd;

interface IAccount {
	public abstract 	int 	getAccountNumber();
	public abstract 	int 	getBalance();
	public abstract 	void deposit( int amount );
	public abstract 	boolean withdraw( int amount );
}