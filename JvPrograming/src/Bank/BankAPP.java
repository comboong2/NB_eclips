package Bank;

import java.util.Scanner;

public class BankAPP {
    static class Keyboard {
        private Scanner kbd = new Scanner(System.in);

        char getSelection() {
            return kbd.next().charAt(0);
        }

        int getAmount() {
            return kbd.nextInt();
        }

        String getName() {
            return kbd.next();
        }
    }

    static class Screen {
        void displayMessage(String m) {
            System.out.println(m);
        }

        void displayPrompt(String m) {
            System.out.print(m);
        }
    }

    static class WithdrawControl {
        public void execute(Account acc, Screen scr, Keyboard kbd) {
            scr.displayPrompt("출금할 금액을 입력하시오: ");
            int amount = kbd.getAmount();
            if (acc.withdraw(amount))
                scr.displayMessage("잔고가 " + acc.getBalance() + " 입니다.");
            else
                scr.displayMessage("잔고가 부족합니다.");
        }
    }

    static class DepositControl {
        public void execute(Account acc, Screen scr, Keyboard kbd) {
            scr.displayPrompt("입금할 금액을 입력하시오: ");
            int amount = kbd.getAmount();
            acc.deposit(amount);
            scr.displayMessage("잔고가 " + acc.getBalance() + " 입니다.");
        }
    }

    static class InquiryControl {
        public void execute(Account acc, Screen scr) {
            scr.displayMessage("잔고가 " + acc.getBalance() + " 입니다.");
        }
    }

    static class TransferControl {
        public void execute(Account acc1, Account acc2, Screen scr, Keyboard kbd) {
                    scr.displayPrompt("입금할 금액을 입력하시오: ");
                    int amount = kbd.getAmount();
                    if (acc1.withdraw(amount)) {
                        acc2.deposit(amount);
                        scr.displayMessage("잔고가 " + acc1.getBalance() + " 입니다.");
                    }else
                        scr.displayMessage("잔고가 부족합니다.");
                }
    }

    static class OpenControl {
        public void execute(Screen scr, Keyboard kbd) {
            Account acc;
            scr.displayMessage("만들 계좌를 선택하시오([1]일반 [2]마이너스 [3]적금 : ");
            char a=kbd.getSelection();
            if (a=='1'){
                acc = new NormalAccount(4,0);
            }
            else if (a=='2'){
                acc = new MinusAccount(4,0, 1000000);
            }
            else if(a=='3'){
                acc = new SavingAccount(4,0, 6);
            }
            else scr.displayMessage("잘못된 선택입니다.");
            scr.displayMessage("완료");
        }
    }

    static class Bank {
        private Screen scr;
        private Keyboard kbd;
        private Account acc1, acc2, acc3;

        public Bank() {
            scr = new Screen();
            kbd = new Keyboard();

            acc1 = new NormalAccount(1, 10000);
            acc2 = new MinusAccount(2, 50000, 1000000);
            acc3 = new SavingAccount(3, 5000, 6);
        }

        // main control
        public void run() {
            while (true) {

                char command = getCommand();
                if (command == '6')
                    break;

                switch (command) {
                    case '1':
                        new InquiryControl().execute(acc1, scr);
                        break;
                    case '2':
                        new DepositControl().execute(acc1, scr, kbd);
                        break;
                    case '3':
                        new WithdrawControl().execute(acc1, scr, kbd);
                        break;
                    case '4':
                        new TransferControl().execute(acc1, acc2, scr, kbd);
                        break;
                    case '5':
                        new OpenControl().execute(scr, kbd);
                        break;
                    default:
                        break;
                }
            }
            System.out.println("Terminated...");
        }

        private char getCommand() { // helper method
            // display menu
            System.out.println("\n\n\t\tM e n u");
            System.out.println("\t\t\t (1) Balance Inquiry");
            System.out.println("\t\t\t (2) Deposit");
            System.out.println("\t\t\t (3) Withdraw");
            System.out.println("\t\t\t (4) Account Transfer");
            System.out.println("\t\t\t (5) Account Opening");
            System.out.println("\t\t\t (6) Terminate");

            // get user selection
            scr.displayPrompt("\n\t\t번호를 입력하시오: ");
            return kbd.getSelection();
        }
    } // end of class Bank
}