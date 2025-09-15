package Hello;

import java.util.Scanner;

public class Study13 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("하나의 문자를 소문자로 입력하세요");
		char a = sc.next().charAt(0);
		sc.close();

		if (a == 'a' || a == 'i' || a == 'o' || a == 'u' || a == 'e') {
			System.out.println("입력하신 문자는 모음입니다.!!^^");
		} else {
			System.out.println("입력하신 문자는 비모음입니다.!!^^");
		}
	}

}