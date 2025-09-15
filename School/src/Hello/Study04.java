package Hello;

import java.util.Scanner;

public class Study04 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int a, b, c, d, f;
		
		System.out.println("컴퓨터 개론 과목의 점수를 입력하시오.");
		a = sc.nextInt();
		
		System.out.println("c언어 프로그래밍 과목의 점수를 입력하시오.");
		b = sc.nextInt();
		
		System.out.println("영어 과목의 점수를 입력하시오.");
		c = sc.nextInt();
		
		System.out.println("일반 수학 과목의 점수를 입력하시오.");
		d = sc.nextInt();
		
		f=(a + b + c + d)/4;
		
		System.out.println("평균점수는");
		System.out.println(f+"점입니다.");
		sc.close();

	}

}
