package Hello;

import java.util.Scanner;

public class Study01 {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("이름 나이 키 몸무게 순으로 입력하시오.");
		
		String name = sc.next();
		int age = sc.nextInt();
		int tall = sc.nextInt();
		int weight = sc.nextInt();
		
		System.out.println("이름:"+name);
		System.out.println("나이:"+age);
		System.out.println("키:"+tall);
		System.out.println("몸무게:"+weight);
		
		sc.close();
	}

}
