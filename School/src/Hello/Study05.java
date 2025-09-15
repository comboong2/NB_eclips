package Hello;

import java.util.Scanner;

public class Study05 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

		int Start, finish, fuel, fe;
		
		System.out.println("출발한 지점의 주행거리계.");
		Start = sc.nextInt();
		
		System.out.println("도착한 지점의 주행거리계.");
		finish = sc.nextInt();
		
		System.out.println("사용한 연료.");
		fuel = sc.nextInt();
		
		fe = (finish - Start)/fuel;
		
		System.out.println("연비는 ");
		System.out.println(fe+"km/1입니다.");
		
		sc.close();
	}

}
