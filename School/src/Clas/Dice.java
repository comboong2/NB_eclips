package Clas;

import java.util.Random;

public class Dice {
	private int a;
	Random rnd = new Random();

	int getFace() {
		return a;
	}

	int roll() {
		return a = rnd.nextInt((6 - 1) + 1) + 1;
	}

	public static void main(String[] args) {
		Dice D1 = new Dice();

		for (int i = 0; i < 10; i++) {
			D1.roll();
			System.out.println("주사위의 숫자는 " + D1.getFace() + "입니다.");
		}
	}
}
