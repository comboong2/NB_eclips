package Hello;

public class Study32 {

	public static void main(String[] args) {
		int[] array = new int[10];

		for (int m = 0; m < array.length; m++) {
			int i = (int) (Math.random() * 100 + 1);
			array[m] = i;
		}
		for (int i = 0; i < array.length; i++)
			System.out.print(array[i] + " ");

	}

}
