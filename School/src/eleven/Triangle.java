package eleven;

public class Triangle extends GeometricObject {
	private double side1=1.0;
	private double side2=1.0;
	private double side3=1.0;
	
	Triangle(){
		
	}
	Triangle(double Side1,double Side2,double Side3){
		side1=Side1;
		side2=Side2;
		side3=Side3;
	}

	public double getSide1() {
		return side1;
	}
	public double getSide2() {
		return side2;
	}
	public double getSide3() {
		return side3;
	}
	double getArea(){
		return (side1+side2+side3)/2;
	}
	double getPerimeter(){
		return side1+side2+side3;
	}
	public String toString(){
		return "Triangle: side1 = " + side1 + " side2 = " + side2 +" side3 = " + side3;
	}
	
	}

