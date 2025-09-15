package Hello;

import java.util.Scanner;

public class Study14 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int tall = 0;
		int weight = 0;
		int Aw = (tall - 100) * 9 / 10;

		System.out.println("키를 입력해주세요 :");
		tall = sc.nextInt();

		System.out.println("몸무게를 입력해주세요 :");
		weight = sc.nextInt();

		if (weight > Aw * 105 / 100) {
			System.out.println("알림>과체중입니다.");
		} else if (weight < Aw * 105 / 100) {
			System.out.println("알림>저체중입니다.");
		} else {
			System.out.println("알림>표준 체중입니다.");
		}
		sc.close();
	}
}