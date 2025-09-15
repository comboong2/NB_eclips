package Hello;

import java.util.Scanner;

public class Study26 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		char b;
		int a = 0, fuel = 0, fe = 0;
		do {
			System.out.println("연료의 양을 입력하시오(L). :");
			fuel = sc.nextInt();

			System.out.println("주행한 거리를 입력하세요(km). :");
			a = sc.nextInt();

			fe = a / fuel;

			System.out.println("연비는 ");
			System.out.println(fe + "km/1입니다.");

			System.out.println("다시 계산하시겠습니까?<Y/N> :");
			b = sc.next().charAt(0);
		} while (b == 'y' || b == 'Y');
		sc.close();
	}

}
