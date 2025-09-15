package Hello;

import java.util.Scanner;

public class Study16 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("사용자가 생일을 입력하세요 <예 1990 10 12> :");
		int a1 = sc.nextInt();
		int b1 = sc.nextInt();
		int c1 = sc.nextInt();

		System.out.println("현재 날짜를 입력하세요	<예 2010 09 15> :");
		int a2 = sc.nextInt();
		int b2 = sc.nextInt();
		int c2 = sc.nextInt();

		int age = a2 - a1;

		if (b2 >= b1)
			if (c2 >= c1)
				System.out.println("당신의 나이는 :" + age);
			else
				System.out.println("당신의 나이는 :" + (age - 1));
		else
			System.out.println("당신의 나이는 :" + (age - 1));

		sc.close();
	}
}
