package Hello;

import java.util.Scanner;

public class Study34 {

	public static void main(String[] args) {
		int val, cnt = 0, sum = 0;
		int[] array = new int[10];
		Scanner sc = new Scanner(System.in);

		System.out.println("정수를 입력하시오");

		val = sc.nextInt();
		while (cnt < 10) {
			array[cnt] = val;
			cnt++;
			if (cnt < 10)
				val = sc.nextInt();
		}
		int min = array[0];
		int max = array[0];
		for (int i = 0; i < cnt; i++) {
			sum = sum + array[i];
			if (array[i] < min)
				min = array[i];
			if (array[i] > max)
				max = array[i];
		}
		System.out.print("합 : " + sum);
		System.out.print(" 최대값 : " + max);
		System.out.print(" 최소값 : " + min);
		sc.close();

	}

}
