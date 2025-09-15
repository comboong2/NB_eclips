package Hello;

import java.util.Scanner;

public class Study25 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("정수를 입력하세요 :");
		int a = sc.nextInt();
		int b = 1;
		int c = 0;
		if (a < 0)
			System.out.println("-오류-");
		else {
			while (b <= a / 3) {
				c = 3 * b;
				System.out.println("[" + c + "]");
				b++;
			}
		}
		sc.close();
	}

}
