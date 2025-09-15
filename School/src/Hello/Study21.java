package Hello;

import java.util.Scanner;

public class Study21 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("하나의 문자를 소문자로 입력하세요");
		char a = sc.next().charAt(0);

		switch (a) {
		case 'a':
			System.out.println("입력하신 문자는 모음입니다!!^^");
			break;
		case 'i':
			System.out.println("입력하신 문자는 모음입니다!!^^");
			break;
		case 'o':
			System.out.println("입력하신 문자는 모음입니다!!^^");
			break;
		case 'u':
			System.out.println("입력하신 문자는 모음입니다!!^^");
			break;
		case 'e':
			System.out.println("입력하신 문자는 모음입니다!!^^");
			break;
		default:
			System.out.println("입력하신 문자는 비모음입니다!!^^");
			break;
		}
		sc.close();
	}

}