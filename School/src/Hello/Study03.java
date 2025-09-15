package Hello;

import java.util.Scanner;

public class Study03 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int money;
		double rate;
		double late;
		
		System.out.println("예금액을 입력하시오:");
		money = sc.nextInt();
		
		System.out.println("연이율을 입력하시오(단위 퍼센트):");
		rate = sc.nextDouble();
		late=(money+money*rate/100)+(money+money*rate/100)*rate/100;
		
		System.out.println("2년 후의 예금액은" + late + "입니다.");
		
		sc.close();
	}

}
