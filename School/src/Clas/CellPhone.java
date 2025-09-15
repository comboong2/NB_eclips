package Clas;

public class CellPhone {
	private String model, brand, color, isOn, camera;

	public String getModel() {
		return model;
	}

	public String setModel(String M) {
		return model = M;
	}

	public String getBrand() {
		return brand;
	}

	public String setBrand(String B) {
		return brand = B;
	}

	public String getColor() {
		return color;
	}

	public String setColor(String C) {
		return color = C;
	}

	public String turnOn() {
		return isOn = "On";
	}

	public String turnOff() {
		return isOn = "Off";
	}

	public String getCamera() {
		return camera;
	}

	public String setCamera(String C) {
		return camera = C;
	}

	public static void main(String[] args) {
		CellPhone ph = new CellPhone();

		ph.setModel("NEXUS ONE");
		ph.setBrand("HTC");
		ph.setColor("Black");
		ph.setCamera("장착");
		ph.turnOn();
		System.out.println("모델명: " + ph.getModel());
		System.out.println("제조사: " + ph.getBrand());
		System.out.println("색상: " + ph.getColor());
		System.out.println("카메라 장착여부: " + ph.getCamera());
		System.out.println("전원: " + ph.isOn);
		System.out.println();

		ph.setModel("NEXUS ONE");
		ph.setBrand("HTC");
		ph.setColor("Black");
		ph.setCamera("미장착");
		ph.turnOff();
		System.out.println("모델명: " + ph.getModel());
		System.out.println("제조사: " + ph.getBrand());
		System.out.println("색상: " + ph.getColor());
		System.out.println("카메라 장착여부: " + ph.getCamera());
		System.out.println("전원: " + ph.isOn);
	}

}
