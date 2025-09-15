package Hello;

import java.util.Scanner;

public class Study12 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("문자를 입력하세요 <R,T,C>");
		char a = sc.next().charAt(0);
		if ((char) a == 'R' || (char) a == 'T' || (char) a == 'C') {
			System.out.println("밑변 길이, 높이를 입력하세요");
			int b = sc.nextInt();
			int c = sc.nextInt();

			if (a == 'R')
				System.out.println("사각형의 면적은" + b * c);
			else if (a == 'T')
				System.out.println("삼각형의 면적은" + b * c / 2);
			else
				System.out.println("원의 면적은" + b / 2 * c / 2 * 3.14);
		} else {
			System.out.println("오류");
		}

		sc.close();
	}
}