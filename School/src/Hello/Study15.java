package Hello;

import java.util.Scanner;
import java.lang.Math;

public class Study15 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("방정식의 계수 a,b,c를 입력 하세요 :");
		double a = sc.nextDouble();
		double b = sc.nextDouble();
		double c = sc.nextDouble();
		double d = b * b - 4 * a * c;
		double e = Math.sqrt(d);

		if (a != 0)
			if (d > 0) {
				System.out.println("양의 실근 :" + (-b + e) / (2 * a));
				System.out.println("음의 실근 :" + (-b - e) / (2 * a));
			} else if (d == 0) {
				System.out.println("실근은 :" + -b / (2 * a));
			} else {
				System.out.println("실수 범위에서 실근이 존재하지 않습니다.");
			}
		else
			System.out.println("실근은 :" + -c / b);

		sc.close();
	}

}