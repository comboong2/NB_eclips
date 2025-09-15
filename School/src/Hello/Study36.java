package Hello;

import java.util.Scanner;

public class Study36 {

	public static void main(String[] args) {
		int idx = 0, cnt = 0;
		int[] A = new int[3];
		int[] B = new int[3];
		Scanner sc = new Scanner(System.in);

		System.out.println("벡터 x를 입력하시오(x1 x2 x3) :");
		int x = sc.nextInt();
		while (idx < 3) {
			A[idx] = x;
			idx++;
			if (idx < 3)
				x = sc.nextInt();
		}
		System.out.println("벡터 y를 입력하시오(y1 y2 y3) :");
		int y = sc.nextInt();
		while (cnt < 3) {
			B[cnt] = y;
			cnt++;
			if (cnt < 3)
				y = sc.nextInt();
		}
		System.out.println("벡터의 합은 vector ( " + (A[0] + B[0]) + " " + (A[1] + B[1]) + " " + (A[2] + B[2]) + " )");
		sc.close();
	}

}
