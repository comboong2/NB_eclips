package Hello;

import java.util.Scanner;

public class Study10 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("물건의 개수를 입력해주세요");
		int a = sc.nextInt();

		if (a >= 10) {
			System.out.println("물건의 전체 가격은 " + a * 90 + "원 입니다.");
		} else {
			System.out.println("물건의 전체 가격은 " + a * 100 + "원 입니다.");
		}
		sc.close();
	}

}