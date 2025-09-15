package Hello;

import java.util.Scanner;

public class Study24 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int a = 0;
		double sum = 0;
		int count = 0;
		System.out.println("정수를 입력하세요(음수가 입력되면 데이터의 끝이라고 간주) :");
		do {
			a = sc.nextInt();
			if (a >= 0) {
				count++;
				sum += a;
			}
		} while (a >= 0);
		System.out.println("산술평균 :" + sum / count);
		sc.close();

	}

}
