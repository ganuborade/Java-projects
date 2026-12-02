package methodPrograms;

public class MethodWithArgu {

	public static void main(String[]args)
	{
		System.out.println("The area is: "+getArea(10));
	}
	public static double getArea(double r)
	{
		return 3.14*r*r;
	}
}

