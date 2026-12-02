package abstractionConcept;
import java.util.Scanner;
public class AbstractionEx3 {
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("---");
		int choice=sc.nextInt();
		sc.nextLine();
		String item=sc.nextLine();
		
		DeliveryPartner dp= DeliveryFactory.getPartner(choice);
		new OrderService().PlaceOrder(dp, item);
		
		
		sc.close();
	}

}
interface DeliveryPartner
{
	boolean deliverOrder(String item);
}
class SwigiiDelivery implements DeliveryPartner
{
	public boolean deliverOrder(String item)
	{
		System.out.println("Handelse delivery via swigii: "+item);
		return true;
	}
}
class ZomatoDelivery implements DeliveryPartner
{
	public boolean deliverOrder(String item)
	{
		System.out.println("Handelse delivery via Zomato: "+item);
		return true;
	}
}
class DunzoDelivery implements DeliveryPartner
{
	public boolean deliverOrder(String item)
	{
		System.out.println("Handelse delivery via dunzo: "+item);
		return true;
	}
}
class ZeptoDelivery implements DeliveryPartner
{
	public boolean deliverOrder(String item)
	{
		System.out.println("Handelse delivery via zepto: "+item);
		return true;
	}
}
class OrderService
{
	void PlaceOrder(DeliveryPartner partner,String item)
	{
		if(partner.deliverOrder(item))
		{
			System.out.println("Order delivered Succesfully.\nEnjoy your meal");
		}
		else
		{
			System.out.println("Delivery Failed.Try agin");
		}
	}
}
class DeliveryFactory
{
	
	static DeliveryPartner getPartner(int choice)
	{
		DeliveryPartner p=null;
		if(choice==1)
		{
			p=new SwigiiDelivery();
		}
		else if(choice==2)
		{
			p=new ZomatoDelivery();
		}
		else if(choice==3)
		{
			p=new DunzoDelivery();
		}
		else if(choice==4)
		{
			p=new ZeptoDelivery();
		}
		else
		{
			System.out.println("Enter valid input");
			System.exit(0);
		}
		return p;
		
	}

	
}