package hahaha;

public class Two {

	static void analysis(int... a) {
		int sum = 0;
		int max = a[0];
		int min = a[0];
		for (int i = 0; i < a.length; i++) {
			sum += a[i];
			if (a[i] < min)
				min = a[i];
			if (a[i] > max)
				max = a[i];
		}
		float evr = sum / a.length;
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