package polymorphism;
import java.util.Scanner;
public class FoodDelivery {
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("---");
		int choice=sc.nextInt();
		//sc.nextLine();
		switch(choice)
		{
			case 1->
			{
				System.out.println("You have selected Pizaa Restarant");
				System.out.println("Enter Reastarant name,rating ,base delivery time and prepration");
				sc.nextLine();
				String restarantName=sc.nextLine();
				double rating=sc.nextDouble();
				int baseDeliveryTime=sc.nextInt();
				int pizaaPrepationTime=sc.nextInt();
				PizaaRestarant p=new PizaaRestarant(restarantName,rating,baseDeliveryTime,pizaaPrepationTime);
				p.showMenu();
				p.calculateDeliveryTime();
			}
			case 2->
			{
				System.out.println("You have selected Burgur Restarant");
				System.out.println("Enter Reastarant name,rating ,base delivery time and fris included");
				sc.nextLine();
				String restarantName=sc.nextLine();
				double rating=sc.nextDouble();
				int baseDeliveryTime=sc.nextInt();
				boolean friesIncluded=sc.nextBoolean();
				BurgurRestarant b=new BurgurRestarant(restarantName,rating,baseDeliveryTime,friesIncluded);
				b.showMenu();
				b.calculateDeliveryTime();
			}
			case 3->
			{
				System.out.println("You have selected South Indian Restarant");
				System.out.println("Enter Reastarant name,rating ,base delivery time and dosa count");
				sc.nextLine();
				String restarantName=sc.nextLine();
				double rating=sc.nextDouble();
				int baseDeliveryTime=sc.nextInt();
				int dosaCount=sc.nextInt();
				SouthIndian s=new SouthIndian(restarantName,rating,baseDeliveryTime,dosaCount);
				s.showMenu();
				s.calculateDeliveryTime();
			}
			default -> System.out.println("Invali input");
		}
		
		sc.close();
	}

}
class Restarant
{
	public String restarantName;
	public double rating;
	public int baseDeliveryTime;
	
	public Restarant(String restarantName,double rating,int baseDeliveryTime)
	{
		this.restarantName=restarantName;
		this.rating=rating;
		this.baseDeliveryTime=baseDeliveryTime;
	}
	
	public void showMenu()
	{
		
	}
	public void calculateDeliveryTime()
	{
		
	}
}
class PizaaRestarant extends Restarant
{
	public int pizaaPrepationTime;
	public PizaaRestarant(String restarantName,double rating,int baseDeliveryTime,int pizaaPrepationTime)
	{
		super(restarantName,rating,baseDeliveryTime);
		this.pizaaPrepationTime=pizaaPrepationTime;
		
	}
	public void showMenu()
	{
		System.out.println("Pizza menu items");
	}
	public void calculateDeliveryTime()
	{
		System.out.println("Delivery Time: "+(pizaaPrepationTime+baseDeliveryTime));
	}
	
}
class BurgurRestarant extends Restarant
{
	public boolean friesIncluded;
	public BurgurRestarant(String restarantName,double rating,int baseDeliveryTime,boolean friesIncluded)
	{
		super(restarantName,rating,baseDeliveryTime);
		this.friesIncluded=friesIncluded;
		
	}
	public void showMenu()
	{
		System.out.println("Burgur menu items");
	}
	public void calculateDeliveryTime()
	{
		if(friesIncluded)
		{
			
			System.out.println("Delivery Time: "+(baseDeliveryTime+5));
		}
		else
		{
			System.out.println("Delivery Time: "+baseDeliveryTime);
		}
	}
}
class SouthIndian extends Restarant
{
	public int dosaCount;
	public SouthIndian(String restarantName,double rating,int baseDeliveryTime,int dosaCount)
	{
		super(restarantName,rating,baseDeliveryTime);
		this.dosaCount=dosaCount;
		
	}
	public void showMenu()
	{
		System.out.println("SouthIndian menu items");
	}
	public void calculateDeliveryTime()
	{
		
		System.out.println("Delivery Time: "+(baseDeliveryTime)+(dosaCount*3));
		
	}
}