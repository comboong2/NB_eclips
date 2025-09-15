package Hello;

import java.util.Scanner;

public class Study35 {

	public static void main(String[] args) {
		int m;
		int[] day = { 31, 29, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };
		Scanner sc = new Scanner(System.in);
		System.out.println("원하는 달을 입력하시오 :");
		m = sc.nextInt();
		System.out.println(m + "월은 " + day[m - 1] + "일까지 있습니다.");
		sc.close();
	}

}
