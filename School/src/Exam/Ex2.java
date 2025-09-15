package Exam;

import java.util.Scanner;

public class Ex2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("정수를 입력하시오. :");
		int a = sc.nextInt();
		int b = 1;
		int x = 0;
		while (b <= 9) {
			x = b * a;
			System.out.println(a + "*" + b + "=" + x);
			b++;
		}
		sc.close();
	}

}
