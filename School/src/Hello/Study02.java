package Hello;

import java.util.Scanner;

public class Study02 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("10000보다 작은 정수를 입력하시오.");
		int n = sc.nextInt();
		
		int a = n / 1000;
		int b = n % 1000 / 100;
		int c = n % 1000 % 100 / 10;
		int d = n % 1000 % 100 % 10;
		
		System.out.println("천의 자리: "+a);
		System.out.println("백의 자리: "+b);
		System.out.println("십의 자리: "+c);
		System.out.println("일의 자리: "+d);
	
		sc.close();
	}

}	
