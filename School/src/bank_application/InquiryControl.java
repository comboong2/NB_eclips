package bank_application;

public class InquiryControl {
	public void execute(Account acc, Screen scr) {
		scr.displayMessage("잔고가 " + acc.getBalance() + " 입니다.");
	}
}
