package Clas;

public class Time
{
	private int hour, minute;
	public int getHour(int H){return hour=H;}
	public int getMinute(int M){return minute=M;}	
	public void setPrint(){System.out.println(hour+"½Ã"+minute+"ºĞ");}
	public static void main(String[] args) {
			Time t = new Time();
			t.getHour(11);
			t.getMinute(35);
			t.setPrint();
	}
};