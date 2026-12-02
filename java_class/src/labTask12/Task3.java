package labTask12;
import java.util.Scanner;
public class Task3 {
	
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the deatils: ");
		String brand=sc.nextLine();
		int temp=sc.nextInt();
		
		int value=sc.nextInt();
		Refrigerator r=new Refrigerator(brand,temp,"CLOSED");
		
		r.decreaseTemperature(value);
		r.openDoor();
		r.closeDoor();
		r.displayRefrigeratorInfo();
	}
}
class Refrigerator
{
	public String brand;
	public int temp;
	public String isDoor="CLOSED";
	
	public Refrigerator(String brand, int temp, String isDoor) {
		
		this.brand = brand;
		this.temp = temp;
		this.isDoor = isDoor;
	}
	
	public void decreaseTemperature(int value)
	{
		temp-=value;
		if(temp<=0)
		{
			temp=1;
		}
	}
	
	public void openDoor()
	{
		isDoor="OPEN";
	}
	
	public void closeDoor()
	{
		isDoor="CLOSED";
	}
	
	public void displayRefrigeratorInfo()

	{
		System.out.println("Brand: "+brand);
		System.out.println("Temperature: "+temp);
		System.out.println("Door Status: "+isDoor);
	}
}
