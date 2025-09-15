package Clas;

public class Television {
	private String isOn;
	private int volume;
	private int channel;

	public int getChannel() {
		return channel;
	}

	public int setChannel(int C) {
		return channel = C;
	}

	public int getVolume() {
		return volume;
	}

	public int setVolume(int V) {
		return volume = V;
	}

	public String turnOn() {
		return isOn = "On";
	}

	public String turnOff() {
		return isOn = "Off";
	}

	public String toString() {
		return isOn + " " + volume + " " + channel;
	}

	public static void main(String[] args) {
		Television tv = new Television();

		tv.setChannel(24);
		tv.setVolume(50);
		tv.turnOn();
		System.out.println(tv.toString());

		tv.setChannel(7);
		tv.setVolume(20);
		tv.turnOff();
		System.out.println(tv.toString());

	}
}
