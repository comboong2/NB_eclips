package Hello;

import java.util.Scanner;

public class Study19 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("+, -, *, / 중 연산 문자를 입력하시오.");
		System.out.println("나가시려면 q 를 입력하시오.");
		char a = sc.next().charAt(0);
		if (a == 'q') {
			System.out.println("--종료--");
		} else {
			System.out.println("두 수를 공백으로 분리하여 입력하시오");

			int b = sc.nextInt();
			int c = sc.nextInt();

			switch (a) {
			case '+':
				System.out.println(b + c);
				break;
			case '-':
				System.out.println(b - c);
				break;
			case '*':
				System.out.println(b * c);
				break;
			case '/':
				System.out.println(b / c);
				break;
			}
		}
		sc.close();
	}

}