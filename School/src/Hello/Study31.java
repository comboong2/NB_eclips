package Hello;

import java.util.Scanner;
import java.util.Random;

public class Study31 {
	public static void main(String[] args) {
		Random rand = new Random();
		Scanner sc = new Scanner(System.in);

		char yn;

		do {
			System.out.println("가위(0), 바위(1), 보(2) 를 선택하세요 :");
			int user = sc.nextInt();

			int com = rand.nextInt(2);

			if (com == 0) {
				if (user == 0)
					System.out.println("컴퓨터는 가위를 내서 사용자와 비겼습니다.!!");
				else if (user == 1)
					System.out.println("컴퓨터는 가위를 내서 사용자가 이겼습니다.!!");
				else if (user == 2)
					System.out.println("컴퓨터는 가위를 내서 사용자가 졌습니다.!!");
			} else if (com == 1) {
				if (user == 0)
					System.out.println("컴퓨터는 바위를 내서 사용자가 졌습니다.!!");
				else if (user == 1)
					System.out.println("컴퓨터는 바위를 내서 사용자와 비겼습니다.!!");
				else if (user == 2)
					System.out.println("컴퓨터는 바위를 내서 사용자가 이겼습니다.!!");
			} else {
				if (user == 0)
					System.out.println("컴퓨터는 보를 내서 사용자가 이겼습니다.!!");
				else if (user == 1)
					System.out.println("컴퓨터는 보를 내서 사용자가 졌습니다.!!");
				else if (user == 2)
					System.out.println("컴퓨터는 보를 내서 사용자와 비겼습니다.!!");
			}
			if (user == 0)
				System.out.print("user : 0");
			if (user == 1)
				System.out.print("user : 1");
			if (user == 2)
				System.out.print("user : 2");

			if (com == 0)
				System.out.println(" com : 0");
			if (com == 1)
				System.out.println(" com : 1");
			if (com == 2)
				System.out.println(" com : 2");
			System.out.println("계속 하시겠습니까? <Y/N>");
			yn = sc.next().charAt(0);

		} while (yn == 'y' || yn == 'Y');
		if (yn == 'n' || yn == 'N')
			System.out.println("-종료-");
		sc.close();
	}
}