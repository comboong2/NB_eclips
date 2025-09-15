package bankd;

import java.util.Scanner;

class Keyboard {
	private Scanner kbd = new Scanner(System.in);

	char		getSelection() 	{ return kbd.next().charAt(0); }
	int 		getAmount() 	{ return kbd.nextInt(); }
	String 	getName() 	{ return kbd.next(); }
}

class Screen {
	void displayMessage(String m) { System.out.println(m); }
	void displayPrompt(String m) { System.out.print(m); }
}
