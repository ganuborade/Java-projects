package hasARelationaship;

public class Composition {
	public static void main(String[]args)
	{
		Engine engine=new Engine("petrol", 440);
		Car c=new Car ("Honda","Red", engine);
		c.displayCar();
	}

}
class Car
{
	String brand;
	String color;
	Engine engine;
	public Car(String brand, String color, Engine engine) {
		
		this.brand = brand;
		this.color = color;
		this.engine = engine;
	}
	public void displayCar()
	{
		System.out.println("Car brand: "+brand);
		System.out.println("Color: "+color);
		System.out.println("Engine Details: ");
		engine.displyEngine();
	}
	
}

class Engine
{
	String fuelRype;
	int hoursePower;
	public Engine(String fuelRype, int hoursePower) {
		
		this.fuelRype = fuelRype;
		this.hoursePower = hoursePower;
	}
	public void displyEngine()
	{
		System.out.println("Fuel Type: "+fuelRype);
		System.out.println("Horse Power: "+hoursePower);
	
	}
}