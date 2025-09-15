package Exam;

import java.util.Random;
import java.util.Scanner;

public class Ex6 {

	public static void main(String[] args) {
		int com_choice, user;
		Scanner sc = new Scanner(System.in);
		Random rnd = new Random();

		for (char cont = 'y'; cont == 'y';) {
			System.out.print(" 가위 (0),바위(1),보(2) 를 선택하세요 : ");
			user = sc.nextInt();

			com_choice = rnd.nextInt(3);

			if (user == 0) {
				if (com_choice == 1)
					System.out.println("컴퓨터는 바위를 내서 컴퓨터가 이겼습니다.!!");
				else if (com_choice == 2)
					System.out.println("컴퓨터는 보를 내서 사용자가 이겼습니다.!!");
				else if (com_choice == 0)
					System.out.println("컴퓨터는 가위를 내서 비겼습니다.!!");
			} else if (user == 1) {
				if (com_choice == 1)
					System.out.println("컴퓨터는 바위를 내서 비겼습니다.!!");
				else if (com_choice == 2)
					System.out.println("컴퓨터는 보를 내서 컴퓨터가 이겼습니다.!!");
				else if (com_choice == 0)
					System.out.println("컴퓨터는가위를 내서 사용자가 이겼습니다.!!");
			} else if (user == 2) {
				if (com_choice == 1)
					System.out.println("컴퓨터는 바위를 내서 사용자가 이겼습니다.!!");
				else if (com_choice == 2)
					System.out.println("컴퓨터는 보를 내서 비겼습니다.!!");
				else if (com_choice == 0)
					System.out.println("컴퓨터는 가위를 내서 컴퓨터가 이겼습니다.!!");
			}
			System.out.println("user : " + user + ", com : " + com_choice);

			System.out.print("계속 하시겠습니까? (‘y’ or ‘n’)");
			cont = sc.next().charAt(0);
		}
		sc.close();
	}
}