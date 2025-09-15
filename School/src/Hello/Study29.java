package Hello;

public class Study29 {

	public static void main(String[] args) {
		int a1 = 0;
		int a2 = 1;
		int a3 = 0;
		System.out.println(a1);
		System.out.println(a2);
		while (a1 + a2 < 5000) {
			a3 = a1 + a2;
			System.out.println(a3);
			a1 = a2;
			a2 = a3;
		}

	}

}
