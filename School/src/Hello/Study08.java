package Hello;

import java.util.Scanner;

public class Study08 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("3개의 정수를 입력하세요<3 4 5>");
		int A = sc.nextInt();
		int B = sc.nextInt();
		int C = sc.nextInt();

		if (A < B) {
			if (A < C)
				System.out.println("가장 작은 값:" + A);
			else
				System.out.println("가장 작은 값:" + C);
		} else {
			if (B < C)
				System.out.println("가장 작은 값:" + B);
			else
				System.out.println("가장 작은 값:" + C);
		}
		sc.close();
	}

}