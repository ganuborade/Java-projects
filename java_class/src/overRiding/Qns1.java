package overRiding;
import java.util.Scanner;
public class Qns1 
{
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		int choice=sc.nextInt();
		
		switch(choice)
		{
			case 1-> 
			{
				double amount =sc.nextDouble();
				sc.nextLine();
				String cardNumber=sc.nextLine();
				CreditCardPayment p=new CreditCardPayment(amount,cardNumber);
				p.pay();
			}
			
			case 2-> 
			{
				double amount =sc.nextDouble();
				sc.nextLine();
				String upiId=sc.nextLine();
				UpiPayment p=new UpiPayment(amount,upiId);
				p.pay();
			}
			
			default -> System.out.println("Invalid Choice ");
		}
		
		
		
		
		
		
		sc.close();
	}
}

class Payment
{
	public double amount;
	public Payment(double amount)
	{
		this.amount=amount;
	}
	
	void pay()
	{
		System.out.println("Processing generic payment of amount : "+amount);
	}
}

class CreditCardPayment extends Payment
{
	public String cardNumber;
	
	public CreditCardPayment(double amount, String cardNumber)
	{
		super(amount);
		this.cardNumber=cardNumber;
	}
	
	void pay()
	{
		System.out.println("Processing credit card  payment of amount : "+amount);
	}
}

class UpiPayment extends Payment
{
	public String upiId;
	
	public UpiPayment(double amount, String upiId)
	{
		super(amount);
		this.upiId=upiId;
	}
	
	void pay()
	{
		System.out.println("Processing UPI ID payment of amount : "+amount);
	}
}