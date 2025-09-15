package star;

import java.util.Scanner;

public class Pm {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int L = sc.nextInt();
		for (int i = 0; i < L; i++) {
			for (int j = L - i; j > 1; j--)
				System.out.print(" ");
			for (int k = 0; k < 2 * i + 1; k++)
				System.out.print("*");
			System.out.println("");
		}
		sc.close();
	}

}
