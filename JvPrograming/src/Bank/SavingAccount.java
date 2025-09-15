package Bank;

class SavingAccount extends Account{
    private double interestRate;

    public SavingAccount(int number, int amount, double interestRate) {
        super(number, amount);
        this.interestRate=interestRate;
    }
    public double addInterestRate() {
        return balance+=(int)balance*interestRate;
    }
}