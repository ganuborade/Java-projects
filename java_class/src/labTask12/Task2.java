package labTask12;
import java.util.Scanner;
public class Task2 {
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter brand name,fuellevel and speed: ");
		String brand=sc.nextLine();
		int fuelLevel=sc.nextInt();
		int speed=sc.nextInt();
		
		int liters=sc.nextInt();
		int value=sc.nextInt();
		
		Car c=new Car(brand,fuelLevel,speed);
		
		c.addFuel( liters);
		c.accelerate( value);
		c.displayCarInfo();
		
	}

}
class Car
{
	public String brand;
	public int fuelLevel;
	public int speed;
	public Car(String brand, int fuelLevel, int speed) {
		
		this.brand = brand;
		this.fuelLevel = fuelLevel;
		this.speed = speed;
	}
	public void addFuel(int liters)
	{
		if(liters>0)
		{
			if(fuelLevel+liters>50)
			{
				
				fuelLevel=50;
			}
			else
			{
				fuelLevel+=liters;
			}
		}
		else
		{
			fuelLevel=fuelLevel;
		}
		
	}
	public void accelerate(int value)
	{
		if(value>0)
		{
			if(speed+value>180)
			{
				speed=180;;
			}
			else
			{
				speed+=value;
			}
		}
		else
		{
			speed=speed;
		}
	}
	public void displayCarInfo()
	{
		System.out.println("Brand: "+brand);
		System.out.println("Fuel Level: "+fuelLevel);
		System.out.println("Speed: "+speed);
	}
	
	
}
