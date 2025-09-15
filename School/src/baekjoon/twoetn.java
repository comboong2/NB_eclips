package baekjoon;

import java.util.Scanner;

public class twoetn {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int N=sc.nextInt();
		int R5=N%5;
		int Q5=N/5;
		int sum=0;
		
		if(N==4||N==7)
			System.out.println("-1");
		else if(R5==0) {
			System.out.println(Q5);
		}
		else if(R5==1||R5==3) {
			sum=Q5+1;
			System.out.println(sum);
		}
		else if(R5==2||R5==4) {
			sum=Q5+2;
		System.out.println(sum);
		}
		
		
		sc.close();
	}

}
