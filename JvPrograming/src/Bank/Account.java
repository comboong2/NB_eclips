package Bank;

class Account implements IAccount {
    protected int accountNumber;
    protected int balance;

    public Account(int number, int amount) {
        accountNumber = number;
        balance = amount;
    }

    public int getAccNum() {
        return accountNumber;
    }

    public int getBalance() {
        return balance;
    }

    public void deposit(int amount) {
        balance += amount;
    }

    public boolean withdraw(int amount) {
        if (amount <= balance) {
            balance -= amount;
            return true;
        } else {
            return false;
        }
    }

    @Override
    public void showAccount() {
        System.out.println("accNum: "+ accountNumber);
        System.out.println("balance: "+ balance);
    }
}