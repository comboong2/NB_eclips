package Exam;

import java.util.Scanner;

public class Ex5 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int count = 0;
		for (int a = 1; a <= 100; a++) {
			for (int b = 1; b <= 100; b++) {
				for (int c = 1; c <= 100; c++) {
					if (b * b + c * c == a * a) {
						System.out.println("[" + a + "]:[" + b + "]:[" + c + "]");
						count++;
					}
				}
			}
		}
		System.out.println(count + "°³");
		sc.close();
	}
}