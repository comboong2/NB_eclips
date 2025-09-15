package Exam;

import java.util.Scanner;

public class Ex3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("연도를 입력하시오 :");
		int a = sc.nextInt();
		int b = 1, count = 0;
		while (b <= a) {
			if ((b % 4 == 0 && b % 100 != 0) || b % 400 == 0) {
				count++;
			}
			b++;
		}
		System.out.println(count);
		sc.close();
	}

}
