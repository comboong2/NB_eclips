package baekjoon;

import java.util.Scanner;

public class tenten {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int M,N;
		int T=sc.nextInt();
		long[] arry= new long[T];
		for (int i = 0; i < T; i++) {
			N=sc.nextInt();
			M=sc.nextInt();
			double sum = 1;
			double up=1;
			
			double down=1;
			for(double i2 = M, i3=N;i3>0;i2--, i3--) {
				//up*=i2;
				sum*=i2/i3;
			}
			/*for(int i3 =N; i3>0;i3--) {
				down*=i3;
			}
			arry[i]=(long) (up/down);

		}*/
		arry[i]=(long) sum;
		}
		for(int i = 0; i < T; i++)
		System.out.println(arry[i]);
		sc.close();
	}

}
