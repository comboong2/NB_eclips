package Exam;

import java.util.Scanner;

public class Ex4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		short a, b;
		Scanner sc = new Scanner(System.in);
		for (char d = 'Y'; d == 'Y';) {
			System.out.println("연료의 양을 입력하시오(1) : ");
			a = sc.nextShort();
			System.out.println("주행한 거리를 입력하세요(km) : ");
			b = sc.nextShort();
			System.out.println("연비는 " + (b / a) + "km/l 입니다.");
			System.out.println("다시 계산하겠습니까?(Y/N) : ");
			d = sc.next().charAt(0);

		}
		sc.close();
	}
}