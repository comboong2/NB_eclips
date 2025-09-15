package hahaha;

public class Twoo {

	static void analysis(int... a) {
		int sum = 0;
		int max = a[0];
		int min = a[0]; 
		for (int x : a) {
			sum+=x;
				if(x>max) {
				max=x;
				}
				if(x<min) {
					min=x;
				}
		}
		float evr = (float) sum/a.length;
		System.out.println("ÃÑÇÕ:" + sum);
		System.out.println("Æò±Õ°ª:" + evr);
		System.out.println("ÃÖ´ñ°ª:" + max);
		System.out.println("ÃÖ¼Ú°ª:" + min);
	}
	
	public static void main(String[] args) {
		analysis(11, 22, 33);
		analysis(11, 22, 33, 44, 55);
		int[] scores1 = {11, 22, 33, 44}; analysis(scores1);
		int[] scores2 = {11, 22, 33, 44, 55, 66}; analysis(scores2);


	}

}
