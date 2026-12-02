package overRiding;
import java.util.Scanner;
public class LabQn2 {
	
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("============================");
		System.out.println("Enter 1 for Car:");
		System.out.println("Enter 2 for bike:");
		System.out.println("Enter 3 for Bus:");
		System.out.println("Enter 4 for Truck:");
		System.out.println("============================");
		System.out.println("Enter your choice: ");
		int choice=sc.nextInt();
		
		switch(choice)
		{
			case 1->
			{
				sc.nextLine();
				String name=sc.nextLine();
				int number=sc.nextInt();
				sc.nextLine();
				String model=sc.nextLine();
				int seatingCap=sc.nextInt();
				Car c=new Car(name,number,model,seatingCap);
				c.start();
				c.playMusic();
				c.display();
				c.stop();
				
				
			}
				case 2->
				{
					sc.nextLine();
					String name=sc.nextLine();
					int number=sc.nextInt();
					sc.nextLine();
					String model=sc.nextLine();
					boolean helmetRequired=sc.nextBoolean();
					Bike b=new Bike(name, number, model, helmetRequired);
					b.start();
					b.doWhelli();
					b.display();
					b.stop();
					
					
				}
					case 3->
					{
						sc.nextLine();
						String name=sc.nextLine();
						int number=sc.nextInt();
						sc.nextLine();
						String model=sc.nextLine();
						int totalPassengers=sc.nextInt();
						Bus a=new Bus(name, number, model,totalPassengers);
						a.start();
						a.collectFare();
						a.display();
						a.stop();
						
						
					}
					case 4->
					{
						sc.nextLine();
						String name=sc.nextLine();
						int number=sc.nextInt();
						sc.nextLine();
						String model=sc.nextLine();
						double loadCapacity =sc.nextDouble();
						Truck l= new Truck (name, number, model,loadCapacity);
						l.start();
						l.transportGoods();
						l.display();
						l.stop();
						
						
					}
	
					default -> System.out.println("Invalid Choice");
		
		}
		
		sc.close();
	}
}
class Vehicle
{
	public String name;
	public int number;
	public String model;
	public Vehicle(String name, int number, String model) {
		
		this.name = name;
		this.number = number;
		this.model = model;
	}
	public void display()
	{
		System.out.println("Name: "+name);
		System.out.println("number: "+number);
		System.out.println("Model: "+model);
	}
	public void start()
	{
		System.out.println("Vehicle started");
	}
	
	public void stop()
	{
		System.out.println("Vehicle stop");
	}
}

class Car extends Vehicle
{
	public int seatingCap;

	public Car(String name, int number, String model, int seatingCap) {
		super(name, number, model);
		this.seatingCap = seatingCap;
	}
	
	public void start()
	{
		System.out.println("Car started");
	}
	
	public void stop()
	{
		System.out.println("Car stop");
	}
	
	public void playMusic()
	{
		System.out.println("Car is playing music");
		
	}
	
	public void display()
	{
		super.display();
		System.out.println("seating Capacity : "+seatingCap);
	}
		
}

class Bike extends Vehicle
{
	public boolean helmetRequired;

	
	public Bike(String name, int number, String model, boolean helmetRequired) {
		super(name, number, model);
		this.helmetRequired = helmetRequired;
	}
	
	public void start()
	{
		System.out.println("Bike started");
	}
	
	public void stop()
	{
		System.out.println("Bike stop");
	}

	public void doWhelli()
	{
		
		System.out.println("Bike is doing wheelie");
		
	}
	
	public void display()
	{
		super.display();
		System.out.println("helmet Required : "+helmetRequired);
	}
		
}
class Bus extends Vehicle
{
	public int totalPassengers;

	
	public Bus(String name, int id, String department, int totalPassengers) {
		super(name, id, department);
		this.totalPassengers = totalPassengers;
	}
	
	public void start()
	{
		System.out.println("Bus started");
	}
	
	public void stop()
	{
		System.out.println("Bus stop");
	}
	public void collectFare()
	{
		
		System.out.println("Bus conductor is collecting fare ");
		
	}
	
	public void display()
	{
		super.display();
		System.out.println("total Passengers : "+totalPassengers);
	}
		
}
class Truck extends Vehicle
{
	public double loadCapacity;

	public Truck(String name, int id, String department, double loadCapacity) {
		super(name, id, department);
		this.loadCapacity = loadCapacity;
	}
	
	public void start()
	{
		System.out.println("Truck started");
	}
	
	public void stop()
	{
		System.out.println("Truck stop");
	}
	public void transportGoods()
	{
		
		System.out.println("Truck is transporting goods");
		
	}
	
	public void display()
	{
		super.display();
		System.out.println("load Capacity : "+loadCapacity);
	}
		
}