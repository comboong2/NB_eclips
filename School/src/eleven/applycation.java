package eleven;
import java.util.*;

public class applycation {

		public static int getMenuOption(Scanner sc) throws IllegalArgumentException
		{
			if(sc != null)
			{
				while(true)
				{
					try
					{
						System.out.print("(1)Add (2)Sort (3)Print (0)Exit: ");
						int option = sc.nextInt();
						if(option < 0 || option >= 4)
							System.out.println("Incorrect input: 0, 1, 2, or 3 is required\n");
						else
							return option;
					}
					catch(InputMismatchException ex)
					{
						System.out.println("Incorrect input: 0, 1, 2, or 3 is required\n");
						sc.nextLine();
					}
				}
			}
			else
			{
				throw new IllegalArgumentException("Incorrect input: 0, 1, 2, or 3 is required");
			}
		}
		
		public static void addTriangle(Scanner sc,
				ArrayList<Triangle> list) throws IllegalArgumentException
		{
			if(sc != null || list != null)
			{ 
				Triangle tri;
				while(true)
				{
					try
					{
						System.out.print("Enter three sides: ");
						tri = new Triangle(sc.nextDouble(), sc.nextDouble(), sc.nextDouble());
						break;
					}
					catch(InputMismatchException ex)
					{
						System.out.println("Incorrect input: double value is required");
						sc.nextLine();
					}
					catch(IllegalArgumentException ex1)
					{
						System.out.println(ex1.getMessage());
					}
				}
				System.out.print("Enter the color: ");
				sc.nextLine();
				tri.setColor(sc.nextLine());
				while(true)
				{
					try
					{
						System.out.print("Enter a boolean value for filled: ");
						tri.setFilled(sc.nextBoolean());
						break;
					}
					catch(InputMismatchException ex1)
					{
						System.out.println("Incorrect input: boolean value is required ");
						sc.nextLine();
					}
				}
				list.add(tri);
				System.out.println("");
			}
			else 
				throw new IllegalArgumentException("");
		
		}
		
		public static void sortTriangles(ArrayList<Triangle> list)
		{
			Triangle triTem;
			for(int i = 1; i < list.size(); i ++)
			{
				for(int j = 0; j < list.size(); j++)
				{
					if(list.get(i).getArea() < list.get(j).getArea())
					{
						triTem = list.get(i);
						for(int k = i; k > j; k--)
						{
							list.set(k, list.get(k - 1));
						}
						list.set(j, triTem);
					}
				}
			}
			
			System.out.println("Insertion sort performed!\n");
		}
		
		public static void printTriangles(ArrayList<Triangle> list)
		{
			switch(list.size())
			{
			case 0:
				System.out.println("The triangle list is empty!\n");
				break;
			case 1:
				System.out.println("The triangle list has 1 triangle:\n" + list.get(0).toString() + "\n");
				break;
			default:
				System.out.println("The triangle list has " + list.size() + " triangles: ");
				for(int i = 0; i < list.size(); i++)
				{
					System.out.println(list.get(i).toString());
				}
				System.out.println("");
			}
		}
		
		public static void main(String[] args)
		{
			ArrayList<Triangle> list = new ArrayList<Triangle>();
			System.out.println("CS332 Triangle List\n");
			Scanner input = new Scanner(System.in);
			int ex;
			do
			{
				ex = getMenuOption(input);
				switch(ex)
				{
				case 1:
					addTriangle(input, list);
					break;
				case 2:
					sortTriangles(list);
					break;
				case 3:
					printTriangles(list);
				}
			} while(ex != 0);
			System.out.println("Goodbye!");
			input.close();

		}
	}
