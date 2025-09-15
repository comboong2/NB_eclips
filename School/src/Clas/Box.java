package Clas;

public class Box {
	int volume;
	double height, length, width;
	boolean tf;

	public Box() {
	}

	public Box(double height, double length, double width, boolean b) {
		this.height = height;
		this.length = length;
		this.width = width;
		tf = b;
	}

	public double setHeight(double a) {
		return height = a;
	}

	public double getHeight() {
		return height;
	}

	public double setLength(double a) {
		return length = a;
	}

	public double getLength() {
		return length;
	}

	public double setWidth(double a) {
		return width = a;
	}

	public double getWidth() {
		return width;
	}

	public int getVolume() {
		return volume = (int) (height * length * width);
	}

	public boolean setTrue() {
		return tf = true;
	}

	public boolean gettf() {
		return tf;
	}

	public boolean setFalse() {
		return tf = false;
	}

	public static void main(String[] args) {
		double vb1, vb2, vb3;
		Box b1 = new Box(3.5, 4.4, 5.0, false), b2 = new Box(), b3 = new Box();

		b3.setHeight(4.0);
		b3.setLength(5.0);
		b3.setWidth(2.4);

		b2.setHeight(7.0);
		b2.setLength(3.0);
		b2.setWidth(10.0);

		vb1 = b1.getVolume();
		vb2 = b2.getVolume();
		vb3 = b3.getVolume();

		System.out.println("박스 1의 부피는 :" + vb1);
		System.out.println("박스 2의 부피는 :" + vb2);
		System.out.println("박스 3의 부피는 :" + vb3);

		if (vb1 < vb2) {
			if (vb2 < vb3)
				System.out.println("박스 3의 크기가 가장 큽니다." + vb3);
			else
				System.out.println("박스 2의 크기가 가장 큽니다." + vb2);
		} else if (vb2 < vb1) {
			if (vb1 < vb3)
				System.out.println("박스 3의 크기가 가장 큽니다. :" + vb3);
			else
				System.out.println("박스 1의 크기가 가장 큽니다." + vb1);
		}

	}
}
