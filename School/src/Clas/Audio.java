package Clas;

class Audio
{
	private static int volume;
	public void setVolume(int level) {volume = level;}
	public static int getVolume() {return volume;}
	public static void main(String[] args) {
		Audio bose = new Audio();
		bose.volume = 50;
		int vol = Audio.getVolume(); 
	}
};