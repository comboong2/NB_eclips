package Hello;

import java.util.Scanner;

public class Study11 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("하나의 영어문자를 입력하세요.");

		char a = sc.next().charAt(0);

		if (65 <= a && a <= 90) {
			System.out.println((char) (a + 32));
		} else {
			System.out.println("대문자로 입력하시오.");
		}
		sc.close();
	}

}