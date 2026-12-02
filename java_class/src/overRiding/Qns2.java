package overRiding;
import java.util.Scanner;
public class Qns2 {
	
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		
		int choice =sc.nextInt();
		switch(choice)
		{
		
			case 1->
			{
				double radius=sc.nextDouble();
				
				Circle c=new Circle(radius);
				System.out.println("The area of circle is: "+c.calculateArea());
			}
			
			case 2->
			{
				double length=sc.nextDouble();
				double width=sc.nextDouble();
				Reactangle r=new Reactangle(length,width);
				System.out.println("The area of reactangle is: "+r.calculateArea());
			}
			
			default -> System.out.println("Invalid choice");
		}
		
		sc.close();
	}

}
class Shape
{
	public double calculateArea()
	{
		System.out.println("Calculating Area ");
		
		return 0;
	}
}

class Circle extends Shape 
{
	public double radius;

	public Circle(double radius) {
		
		this.radius = radius;
	}
	public double calculateArea()
	{
		return 3.14*radius*radius;
	}
}

class Reactangle extends Shape 
{
	public double length;
	public double width;

	
	public Reactangle(double length, double width) {
		
		this.length = length;
		this.width = width;
	}

	
	public double calculateArea()
	{
		return length*width;
	}
}
