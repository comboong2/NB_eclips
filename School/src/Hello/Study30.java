package Hello;

public class Study30 {

	public static void main(String[] args) {
		int i = 0;
		int j;
		int k;
		int num = 4;

		while (i < num) {

			j = 1;
			while (j < num - i) {
				System.out.print(" ");
				j++;
			}
			k = 0;
			while (k < i * 2 + 1) {
				System.out.print("*");
				k++;
			}
			System.out.println();
			i++;
		}
	}

}
