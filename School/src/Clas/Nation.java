package Clas;

public class Nation {
	String country;
	int population, area, income;

	public Nation() {
	}

	public Nation(String country, int population, int area, int income) {
		this.country = country;
		this.population = population;
		this.area = area;
		this.income = income;
	}

	public String setCountry(String a) {
		return country = a;
	}

	public String getCountry() {
		return country;
	}

	public int setPopulation(int a) {
		return population = a;
	}

	public int getPopulation() {
		return population;
	}

	public int setArea(int a) {
		return area = a;
	}

	public double getArea() {
		return area;
	}

	public int setIncome(int a) {
		return income = a;
	}

	public double getIncome() {
		return income;
	}

	public static void main(String[] args) {
		double p1, p2, p3;
		Nation n1 = new Nation("¥Î«—πŒ±π", 4977, 100032, 17074), n2 = new Nation("¿œ∫ª", 12728, 377835, 39731),
				n3 = new Nation();
		n3.setCountry("¡ﬂ±π");
		n3.setPopulation(133004);
		n3.setArea(9596960);
		n3.setIncome(3677);

		p1 = n1.getIncome();
		p2 = n2.getIncome();
		p3 = n3.getIncome();

		System.out.println("±π∞°¿Ã∏ß :" + n1.getCountry());
		System.out.println("¿Œ±∏ :" + n1.getPopulation() + "∏∏∏Ì");
		System.out.println("≥–¿Ã :" + n1.getArea() + "km^2");
		System.out.println("±ππŒº“µÊ :" + n1.getIncome() + "$");

		System.out.println("±π∞°¿Ã∏ß :" + n2.getCountry());
		System.out.println("¿Œ±∏ :" + n2.getPopulation() + "∏∏∏Ì");
		System.out.println("≥–¿Ã :" + n2.getArea() + "km^2");
		System.out.println("±ππŒº“µÊ :" + n2.getIncome() + "$");

		System.out.println("±π∞°¿Ã∏ß :" + n3.getCountry());
		System.out.println("¿Œ±∏ :" + n3.getPopulation() + "∏∏∏Ì");
		System.out.println("≥–¿Ã :" + n3.getArea() + "km^2");
		System.out.println("±ππŒº“µÊ :" + n3.getIncome() + "$");

		if (p1 < p2) {
			if (p2 < p3) {
				System.out.println("∞°¿Â ±ππŒº“µÊ¿Ã ≥Ù¿∫ ±π∞° ");
				System.out.println("±π∞°¿Ã∏ß :" + n3.getCountry());
				System.out.println("¿Œ±∏ :" + n3.getPopulation() + "∏∏∏Ì");
				System.out.println("≥–¿Ã :" + n3.getArea() + "km^2");
				System.out.println("±ππŒº“µÊ :" + n3.getIncome() + "$");
			} else {
				System.out.println("∞°¿Â ±ππŒº“µÊ¿Ã ≥Ù¿∫ ±π∞° ");
				System.out.println("±π∞°¿Ã∏ß :" + n2.getCountry());
				System.out.println("¿Œ±∏ :" + n2.getPopulation() + "∏∏∏Ì");
				System.out.println("≥–¿Ã :" + n2.getArea() + "km^2");
				System.out.println("±ππŒº“µÊ :" + n2.getIncome() + "$");
			}
		} else if (p2 < p1) {
			if (p1 < p3) {
				System.out.println("∞°¿Â ±ππŒº“µÊ¿Ã ≥Ù¿∫ ±π∞° ");
				System.out.println("±π∞°¿Ã∏ß :" + n3.getCountry());
				System.out.println("¿Œ±∏ :" + n3.getPopulation() + "∏∏∏Ì");
				System.out.println("≥–¿Ã :" + n3.getArea() + "km^2");
				System.out.println("±ππŒº“µÊ :" + n3.getIncome() + "$");
			} else {
				System.out.println("∞°¿Â ±ππŒº“µÊ¿Ã ≥Ù¿∫ ±π∞°");
				System.out.println("±π∞°¿Ã∏ß :" + n1.getCountry());
				System.out.println("¿Œ±∏ :" + n1.getPopulation() + "∏∏∏Ì");
				System.out.println("≥–¿Ã :" + n1.getArea() + "km^2");
				System.out.println("±ππŒº“µÊ :" + n1.getIncome() + "$");
			}
		}

	}

}
