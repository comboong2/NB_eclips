package nine;

import java.lang.Math;
import java.util.Scanner;

public class QuadraticEquation {
	private double a;
	private double b;
	private double c;

	public QuadraticEquation(double A, double B, double C) {
		a = A;
		b = B;
		c = C;
	}

	public double getA() {
		return a;
	}

	public double getB() {
		return b;
	}

	public double getC() {
		return c;
	}

	double getDiscriminant() {
		return b * b - 4 * a * c;
	}

	double getRoot1() {
		if (b * b - 4 * a * c < 0)
			return 0;
		return -b + Math.sqrt(b * b - 4 * a * c) / (2 * a);
	}

	double getRoot2() {
		if (b * b - 4 * a * c < 0)
			return 0;
		return -b - Math.sqrt(b * b - 4 * a * c) / (2 * a);
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("a, b, c를 입력하시오: ");
		double a = sc.nextDouble();
		double b = sc.nextDouble();
		double c = sc.nextDouble();

		QuadraticEquation equation = new QuadraticEquation(a, b, c);
		double discriminant = equation.getDiscriminant();

		if (discriminant > 0) {
			System.out.println("해는: " + equation.getRoot1() + " , " + equation.getRoot2());
		} else if (discriminant == 0) {
			System.out.println("해는: " + equation.getRoot1());
		} else {
			System.out.println("해가 없다.");

		}
	}

}
