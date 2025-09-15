package bank_application;

import java.util.Scanner;

public class Keyboard {
	private Scanner kbd = new Scanner(System.in);

	char		getSelection() 	{ return kbd.next().charAt(0); }
	int 		getAmount() 		{ return kbd.nextInt(); }
	String 	getName() 		{ return kbd.next(); }
}
