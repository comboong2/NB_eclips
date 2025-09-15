package Bank;

public interface IAccount { // Define account’s interface

    public int getAccNum();

    public int getBalance();

    public void deposit(int 금액);

    public boolean withdraw(int 금액);

    public void showAccount(); // For test

} // 또는 abstract class
