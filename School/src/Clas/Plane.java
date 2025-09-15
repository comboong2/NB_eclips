package Clas;

public class Plane {
	private String model;
	private int passenger, num;

	public Plane() {
		num = 0;
	}

	public Plane(int a) {
		num = a;
	}

	public Plane(int a, String b) {
		num = a;
		model = b;
	}

	public Plane(int a, String b, int c) {
		num = a;
		model = b;
		passenger = c;
	}

	public String setModel(String a) {
		return model = a;
	}

	public String getModel() {
		return model;
	}

	public int setPassenger(int a) {
		return passenger = a;
	}

	public int getPassenger() {
		return passenger;
	}

	public int setNum(int a) {
		return num = a;
	}

	public int getNum() {
		return num;
	}
	public  void print() {
		System.out.println("½Äº°¹øÈ£ :"+num);
		System.out.println("¸ðµ¨ :"+model);
		System.out.println("½Â°´¼ö :"+passenger);
	}

	public static void main(String[] args) {
		Plane p1 = new Plane(), p2 = new Plane(1), p3 = new Plane(2, "B-747"), p4 = new Plane(3, "A-330", 80);
		p1.setModel("A-380");
		p1.setPassenger(60);
		p2.setModel("B-787");
		p2.setPassenger(120);
		p3.setPassenger(140);
		p1.print();
		p2.print();
		p3.print();
		p4.print();
	}
}
