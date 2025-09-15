package Hello;

import java.util.Scanner;

public class Study18 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("소득을 입력하세요 (만원) :");
		int a = sc.nextInt();

		if (a <= 1000)
			System.out.println("소득세는 " + a * 8 / 100 + "입니다.!");
		if (1000 < a && a <= 4000)
			System.out.println("소득세는 " + a * 17 / 100 + "입니다.!");
		if (4000 < a && a <= 8000)
			System.out.println("소득세는 " + a * 26 / 100 + "입니다.!");
		if (8000 < a)
			System.out.println("소득세는 " + a * 35 / 100 + "입니다.!");
		sc.close();
	}

}
