package Clas;

public class Employee{
	private static String name ,number;
	private static int salary;
	
	public String getName() {return name; }
	public String setName(String N) {return name=N; }
	public String getNumber() {return number; }
	public String setNumber(String N) {return number=N; }
	public int getSalary() {return salary; }
	public int setSalary(int S) {return salary=S; }
	
	public static void main(String[] args) {
		Employee emp = new Employee();
		emp.setName("홍길동"); emp.setNumber("010-1234-5678"); emp.setSalary(40000000);
		System.out.println("이름: "+name+", 전화번호: "+number+", 연봉: "+salary+"원");
}
}   