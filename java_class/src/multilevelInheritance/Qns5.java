package multilevelInheritance;
import java.util.Scanner;
public class Qns5 {
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		
		String vehicleNumber=sc.nextLine();
		String fualType=sc.nextLine();
		double rentPerDay=sc.nextDouble();
		double luxuaryCharge=sc.nextDouble();
		int days=sc.nextInt();
		
		LuxuaryCar lc=new LuxuaryCar(vehicleNumber, fualType, rentPerDay,luxuaryCharge);
		
		lc.calculateRent(days);
		lc.calculateFinalRent(days);
		
		sc.close();
	}

}
class Vehicle
{
	public String vehicleNumber;
	public String fualType;
	
	public Vehicle(String vehicleNumber, String fualType) {
		
		this.vehicleNumber = vehicleNumber;
		this.fualType = fualType;
	}
	
	public void display()
	{
		System.out.println("Vehicle Number : "+vehicleNumber);
		System.out.println("fual type : "+fualType);
	}
	
}
class Car extends Vehicle
{
	public double rentPerDay;
	
	public Car(String vehicleNumber, String fualType, double rentPerDay)
	{
		super(vehicleNumber,fualType);
		this.rentPerDay=rentPerDay;
	}
	
	public void calculateRent(int days)
	{
		System.out.println("Total Rent : "+(days*rentPerDay));
	}

}
class LuxuaryCar extends Car
{
	public double luxuaryCharge;

	public LuxuaryCar(String vehicleNumber, String fualType, double rentPerDay, double luxuaryCharge) {
		super(vehicleNumber, fualType, rentPerDay);
		this.luxuaryCharge = luxuaryCharge;
	}
	
	public void calculateFinalRent(int days)
	{
		System.out.println("Final Total Rent : "+((days*rentPerDay)+luxuaryCharge));
	}
}