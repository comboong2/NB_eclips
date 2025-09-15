package Clas;

import java.util.Scanner;

public class Complex {
	int real;
	double imagin;

	void getReal() {
	}

	int setReal(int a) {
		return real = a;
	}

	void getImagin() {
	}

	double setImagin(double a) {
		return imagin = a;
	}

	public String toString() {
		return real + " + " + imagin + "i";
	}

	int plusReal(int a, int b) {
		return real = a + b;
	}

	double plusImagin(double a, double b) {
		return imagin = a + b;
	}

	int minusReal(int a, int b) {
		return real = a - b;
	}

	double minusImagin(double x, double y) {
		return imagin = x - y;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Complex nb1 = new Complex();
		Complex nb2 = new Complex();
		Complex nb3 = new Complex();
		Complex nb4 = new Complex();
		int a1, a2;
		double b1, b2;

		System.out.println("1번째 실수부와 허수부를 입력하세요 :");
		nb1.setReal(a1 = sc.nextInt());
		nb1.setImagin(b1 = sc.nextDouble());

		System.out.println("2번째 실수부와 허수부를 입력하세요 :");
		nb2.setReal(a2 = sc.nextInt());
		nb2.setImagin(b2 = sc.nextDouble());

		nb3.plusReal(a1, a2);
		nb3.plusImagin(b1, b2);

		nb4.minusReal(a1, a2);
		nb4.minusImagin(b1, b2);

		System.out.println("복소수는 : " + nb1.toString());
		System.out.println("복소수는 : " + nb2.toString());
		System.out.println("합은 : " + nb3.toString());
		System.out.println("차는 : " + nb4.toString());
		
		sc.close();
	}

}
