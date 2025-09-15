package hahaha;

public class Triangle {
	public float findArea(int side,int h) {
	int s=side*h/2;
	return s;
	}
	public float findArea(int num1, int num2, int num3) {
		int s=(num1+num2+num3)/2;
		return s;
	}

	public static void main(String[] args) {
		Triangle t1 = new Triangle();
		System.out.println(t1.findArea(10,20));
		System.out.println(t1.findArea(10,15,20));
		
		

	}

}
