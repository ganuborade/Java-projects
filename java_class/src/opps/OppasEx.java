package opps;
import java.util.*;
public class OppasEx {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("---");
		int choice=sc.nextInt();
		sc.nextLine();
		String item=sc.nextLine();
		DeliveryPartner p=Deliveryfactry.getPartner(choice);
		new OrderService().placeOrder(p, item);
		
		sc.close();
	}	
}
interface DeliveryPartner
{
	boolean deliverOrder(String item);
}
class SwiggyDelivery implements DeliveryPartner
{
	public boolean deliverOrder(String item)
	{
		System.out.println("Handles delivery via Swiggy : ");
		return true;
	}
}
class ZomatoDelivery implements DeliveryPartner
{
	public boolean deliverOrder(String item)
	{
		System.out.println("Handles delivery via zomato : ");
		return true;
	}
}
class ZeptoDelivery implements DeliveryPartner
{
	public boolean deliverOrder(String item)
	{
		System.out.println("Handles delivery via zepto : ");
		return true;
	}
}

class Deliveryfactry
{
	static DeliveryPartner getPartner(int choice)
	{
		DeliveryPartner p = null;
		if(choice==1)
		{
			p = new SwiggyDelivery();
		}
		else if(choice==2)
		{
			p = new ZomatoDelivery();
		}
		else if(choice==3)
		{
			p = new ZeptoDelivery();
		}
		else
		{
			System.out.println("Enter valid input : ");
			System.exit(0);
		}
		return p;
	}
}
class OrderService
{
	void placeOrder(DeliveryPartner partner, String item)
	{
		if(partner.deliverOrder(item))
		{
			System.out.println("Order delivered successfully.\nEnjoy your meal!");
		}
		else
		{
			System.out.println("Delivery failed. Try again.");}
		}
}