package inheritance;
import java.util.Scanner;
public class Qns2 {

	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		
		String productName=sc.nextLine();
		double price=sc.nextDouble();
		double quantity=sc.nextDouble();
		double discount=sc.nextDouble();
		
		DiscountProduct d=new DiscountProduct(productName,price,quantity,discount);
		
		d.displaydt();
		
}
}
class Product{
	
	public String productName;
	public double price;
	public double quantity;
	public Product(String productName, double price, double quantity) {
		
		this.productName = productName;
		this.price = price;
		this.quantity = quantity;
	}
	
	public void displaydt()
	{
		System.out.println("Product Name :"+productName);
		System.out.println("Price :"+price);
		System.out.println("quentity :"+quantity);
		System.out.println("Total  :"+calculateTotal());
	}
	public double calculateTotal()
	{
		return price*quantity;
	}
}

class DiscountProduct extends Product
{
	public double discount;
	
	public DiscountProduct(String productName,double price,double quantity,double discount)
	{
		super(productName,price,quantity);
		this.discount=discount;
	}
	
	public void displaydt()
	{
		super.displaydt();
	}
	public double calculateTotal() {
		
		double total=price*quantity;
		return total-((total*discount)/100);
	}
	
	
}