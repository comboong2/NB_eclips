package Hello;

import java.util.Scanner;

public class Study37 {

	public static void main(String[] args) {
		final int SIZE = 64;
		int[] array = new int[SIZE];
		Scanner sc = new Scanner(System.in);
		int val, idx = 0;
		System.out.println("10진수를 입력하시오.:");
		val = sc.nextInt();
		while (true) {
			array[idx] = val % 2;
			val = val / 2;
			idx++;
			if (val == 0)
				break;
		}
		for (int i = 0; i < array.length / 2; i++) {
			int temp = array[i];
			array[i] = array[array.length - (i + 1)];
			array[array.length - (i + 1)] = temp;
		}
		for (int a = SIZE - idx; a < SIZE; a++)
			System.out.print(array[a]);
		sc.close();
	}

}