package Hello;

import java.util.Scanner;

public class Study33 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[] array = new int[10];
		int val, idx = 0;
		System.out.println("정수를 입력하시오: ");
		val = sc.nextInt();
		while (idx < 10) {
			array[idx] = val;
			idx++;
			if (idx < 10)
				val = sc.nextInt();

		}
		for (int i = 0; i < array.length / 2; i++) {
			int temp = array[i];
			array[i] = array[array.length - (i + 1)];
			array[array.length - (i + 1)] = temp;
		}
		for (int e : array)
			System.out.print(e + " ");
		sc.close();
	}

}
