package Clas;

public class Student {

	private int age, number;
	private String name;

	public Student(int a) {
		number = a;
	}

	public Student(int a, String b) {
		number = a;
		name = b;
	}

	public Student(String a) {
		name = a;
	}

	public Student(int a, int b, String c) {
		age = a;
		number = b;
		name = c;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public int getNumber() {
		return number;
	}

	public void setNumber(int number) {
		this.number = number;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public static void main(String[] args) {

	}

}
