package Hello;

import java.util.Scanner;

public class Study07 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int x1, x2, x3, y1, y2, y3 = 0;
		
		System.out.println("1번째점을입력하세요<x1,y1>");
		x1 = sc.nextInt();
		y1 = sc.nextInt();

		System.out.println("2번째점을입력하세요<x2,y2>");
		x2 = sc.nextInt();
		y2 = sc.nextInt();
		
		System.out.println("3번째점을입력하세요<x3,y3>");
		x3 = sc.nextInt();
		y3 = sc.nextInt();
		
		if (y1-y2/x1-x2 == y1-y3/x1-x3) {
			System.out.println("알림>삼각형을 만들수 없습니다.");
		} else {
			System.out.println("알림>삼각형을 만들수 있습니다.");
		}

		sc.close();
	}

}
