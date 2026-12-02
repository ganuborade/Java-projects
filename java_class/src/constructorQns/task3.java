package constructorQns;
import java.util.Scanner;
public class task3 {
	
	public static void main(String[]args)
	{
		 Scanner sc=new Scanner(System.in);
		 System.out.println("Enter mobile name ,price and battry percentage: ");
		 String name=sc.nextLine();
		 int price=sc.nextInt();
		 int battryPercentage=sc.nextInt();
		 
		 int inAmount=sc.nextInt();
		 int deAmount=sc.nextInt();
		 
		 Mobile m=new Mobile(name,price,battryPercentage);
		 
		 m.chargeBattery( inAmount);
		 m.useMobile( deAmount);
		 m.displayMobileInfo();
		 
		 
		sc.close();
	}

	
}
class Mobile
{
	public String name;
	public int price;
	public int battryPercentage;
	public Mobile(String name, int price, int battryPercentage) {
		
		this.name = name;
		this.price = price;
		this.battryPercentage = battryPercentage;
	}
	
	public void chargeBattery(int inAmount)
	{
		if(battryPercentage+inAmount>100)
		{
			battryPercentage=100;
		}
		else
		{
			battryPercentage+=inAmount;
			
		}
	}
	public void useMobile(int deAmount)
	{
		if(battryPercentage-deAmount<0)
		{
			battryPercentage=0;
		}
		else
		{
			battryPercentage-=deAmount;
		}
	}
	public void displayMobileInfo()
	{
		System.out.println("Brand: "+name);
		System.out.println("Price: "+price);
		System.out.println("Battery Percentage: "+battryPercentage);
	}
	
}

