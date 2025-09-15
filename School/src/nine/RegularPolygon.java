package nine;

import java.lang.Math;

public class RegularPolygon {
	private int n = 3;
	private double side = 1;
	private double x = 0;
	private double y = 0;

	RegularPolygon() {
	}

	RegularPolygon(int N, double Side) {
		n = N;
		side = Side;
	}

	RegularPolygon(int N, double Side, double X, double Y) {
		n = N;
		side = Side;
		x = X;
		y = Y;
	}

	public int getN() {
		return n;
	}

	public void setN(int n) {
		this.n = n;
	}

	public double getSide() {
		return side;
	}

	public void setSide(double side) {
		this.side = side;
	}

	public double getX() {
		return x;
	}

	public void setX(double x) {
		this.x = x;
	}

	public double getY() {
		return y;
	}

	public void setY(double y) {
		this.y = y;
	}

	double getPerimeter() {
		return n * side;
	}

	double getArea() {
		return n * side * side / (4 * Math.tan(Math.PI / n));
	}

	public static void main(String[] args) {
		RegularPolygon Rp1 = new RegularPolygon();
		RegularPolygon Rp2 = new RegularPolygon(6, 4);
		RegularPolygon Rp3 = new RegularPolygon(10, 4, 5.6, 7.8);

		System.out.println(Rp1.getPerimeter() + " , " + Rp1.getArea());
		System.out.println(Rp2.getPerimeter() + " , " + Rp2.getArea());
		System.out.println(Rp3.getPerimeter() + " , " + Rp3.getArea());
	}

}
