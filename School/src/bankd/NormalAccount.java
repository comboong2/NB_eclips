package bankd;

class NormalAccount extends Account {
	public NormalAccount( int number, int amount )  {
		super( number, amount );
	}

	public boolean withdraw( int amount ) { 
		if (amount <= balance) {
			balance -= amount; 
			return true;
		} else {
			return false;
		}
	} 
}