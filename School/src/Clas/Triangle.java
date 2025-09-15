package Clas;

import java.util.Scanner;

public class Triangle {

	private int wide, high;

	int getWide() {
		return wide;
	}

	int setWide(int a) {
		return wide = a;
	}

	int getHigh() {
		return high;
	}

	int setHigh(int a) {
		return high = a;
	}

	double getArea() {
		return wide * high / 2;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		Triangle tg = new Triangle();

		System.out.println("»ï°¢ÇüÀÇ ¹Ø¸é :");
		tg.setWide(sc.nextInt());
		System.out.println("»ï°¢ÇüÀÇ ³ôÀÌ :");
		tg.setHigh(sc.nextInt());
		System.out.println("»ï°¢ÇüÀÇ ³ĞÀÌ´Â " + tg.getArea() + "ÀÔ´Ï´Ù.");

		sc.close();
	}

}
