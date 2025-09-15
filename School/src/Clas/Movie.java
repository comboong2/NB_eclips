package Clas;

public class Movie {
	String name, director;
	double point;

	public Movie() {
	}

	public Movie(String name, String director, double score) {
		this.name = name;
		this.director = director;
		this.point = score;
	}

	public String setName(String a) {
		return name = a;
	}

	public String getName() {
		return name;
	}

	public String setDirector(String a) {
		return director = a;
	}

	public String getDirecotr() {
		return director;
	}

	public double setPoint(double a) {
		return point = a;
	}

	public double getPoint() {
		return point;
	}

	public static void main(String[] args) {
		double p1, p2, p3;
		Movie m1 = new Movie("아저씨", "이정범", 9.28), m2 = new Movie("슈퍼배드", "피에르 꼬팽", 8.96), m3 = new Movie();

		m3.setName("무적자");
		m3.setDirector("송해성");
		m3.setPoint(6.08);

		p1 = m1.getPoint();
		p2 = m2.getPoint();
		p3 = m3.getPoint();

		System.out.println("영화제목 :" + m1.getName());
		System.out.println("감독 :" + m1.getDirecotr());
		System.out.println("평점 :" + m1.getPoint());

		System.out.println("영화제목 :" + m2.getName());
		System.out.println("감독 :" + m2.getDirecotr());
		System.out.println("평점 :" + m2.getPoint());

		System.out.println("영화제목 :" + m3.getName());
		System.out.println("감독 :" + m3.getDirecotr());
		System.out.println("평점 :" + m3.getPoint());

		if (p1 < p2) {
			if (p2 < p3)
				System.out.println("가장 평점이 좋은 영화 :" + m1.getName());
			else
				System.out.println("가장 평점이 좋은 영화 :" + m2.getName());
		} else if (p2 < p1) {
			if (p1 < p3)
				System.out.println("가장 평점이 좋은 영화 :" + m3.getName());
			else
				System.out.println("가장 평점이 좋은 영화 :" + m1.getName());
		}

	}

}
