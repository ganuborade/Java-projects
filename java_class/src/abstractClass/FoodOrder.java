package abstractClass;
import java.util.Scanner;
public class FoodOrder {

	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("---");
		int choice=sc.nextInt();
		sc.nextLine();
		String orderId=sc.nextLine();
		double price=sc.nextDouble();
		FoodItem food=null;
		switch(choice)
		{
			case 1->
			{
				
				food =new Pizaa(orderId,price);
				food.prepareFood();
				food.showDetails();
				
			}
			case 2->
			{
				
				food =new Burgur(orderId,price);
				food.prepareFood();
				food.showDetails();
				
			}
			case 3->
			{
				
				food =new Pasta(orderId,price);
				food.prepareFood();
				food.showDetails();
				
			}
			default -> System.out.println("Invalid input");
		}
		
		
		
		
		sc.close();
	}
}
abstract class FoodItem
{
	public String orderId;
	public double price;
	
	public FoodItem(String orderId, double price) {
		
		this.orderId = orderId;
		this.price = price;
	}
	void showDetails()
	{
		System.out.println("Order ID: "+orderId);
		System.out.println("Price: "+price);
	}
	abstract void prepareFood();
}
class Pizaa extends FoodItem
{
	public Pizaa(String orderId, double price) {
		super(orderId,price);
		
	}
	void prepareFood()
	{
		System.out.println("Preparing Pizza with toppings");
	}
}
class Burgur extends FoodItem
{
	public Burgur(String orderId, double price) {
		super(orderId,price);
		
	}
	void prepareFood()
	{
		System.out.println("Preparing Burgur with patty");
	}
}
class Pasta extends FoodItem
{
	public Pasta(String orderId, double price) {
		super(orderId,price);
		
	}
	void prepareFood()
	{
		System.out.println("Preparing Burgur with souse");
	}
}