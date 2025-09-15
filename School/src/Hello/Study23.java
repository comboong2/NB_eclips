package Hello;

public class Study23 {

	public static void main(String[] args) {
		int a = 0, b = 0, sum1 = 0, sum2 = 0;
		int i = 10;
		int j = 1;

		while (j <= 5) {
			a = j;
			sum1 += a;
			j++;
		}
		if (j == 6) {
			while (i <= 30) {
				b = sum1 * i;
				sum2 += b;
				i++;
			}
		}
		System.out.println(sum2);
	}

}
