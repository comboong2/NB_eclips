package hahaha;

import java.util.Scanner;

public class Twooo {

	static void analysis(String... a) {
		int sum = 0;
		int max = Integer.parseInt(a[0]);
		int min = Integer.parseInt(a[0]);
		for (int i = 0; i < a.length; i++) {
			int value = Integer.parseInt(a[i]);
			sum += value;
			if (value < min)
				min = value;
			if (value > max)
				max = value;
		}
		float evr = (float) sum / a.length;

		System.out.println("총합:" + sum);
		System.out.println("평균값:" + evr);
		System.out.println("최댓값:" + max);
		System.out.println("최솟값:" + min);
	}
	

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		while (true)
		{
			System.out.print("몇개의 숫자를 입력하시겠습니까(종료:0) : ");
			int count = sc.nextInt();
			
			if(count == 0)
				break;
			
			String[] arr = new String[count];
			
			for (int i = 0; i < arr.length; i++)
			{
				arr[i] = sc.next();
			}
			analysis(arr);
		}
	}

}
