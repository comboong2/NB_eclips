package Hello;

import java.util.Scanner;

public class Study28 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int p = 1;
		System.out.println("순열의 n값과 r값을 입력하시오 :");
		int n = sc.nextInt();
		int r = sc.nextInt();
		int a = n;

		while (n > r - 1) {
			p = n * p;
			n--;
		}
		System.out.print(a + "P" + r + "순열의 값은 " + p + "입니다.");
		sc.close();
	}

}
