package Hello;

public class Study27 {

	public static void main(String[] args) {
		int count = 0;
		int a = 1;
		while (a < 99) {
			a++;
			int b = 1;
			while (b < 99) {
				b++;
				int c = 1;
				while (c < 99) {
					c++;
					if (a * a + b * b == c * c) {
						count++;
						System.out.println(a + " : " + b + " : " + c);
					}
				}
			}
		}
		System.out.printf("ÃÑ " + count + "°³ ÀÔ´Ï´Ù.");
	}
}