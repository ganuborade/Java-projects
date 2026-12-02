package abstractionConcept;
import java.util.Scanner;
public class AbstractionEx1
{
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("---");
		int choice=sc.nextInt();
		double amount=sc.nextDouble();
		
		Pyment object=PymentFactory.getPymentObject(choice);
		
		new LoanService().clearLoan(object, amount);
		
		sc.close();
	}
}
interface Pyment
{
	boolean pay(double amount);
}
class UPIPyment implements Pyment
{
	public boolean pay(double amount)
	{
		System.out.println("Pyment using UPI");
		return true;
	}
}
class CreditCardPyment implements Pyment
{
	public boolean pay(double amount)
	{
		System.out.println("Pyment using Credit Card");
		return true;
	}
}
class CryptoPyment implements Pyment
{
	public boolean pay(double amount)
	{
		System.out.println("Pyment using Crypto Pyment");
		return true;
	}
}
class LoanService
{
	void clearLoan(Pyment p,double amount)
	{
		if(p.pay(amount))
		{
			
			System.out.println("Loan cleard successfully");
			System.out.println("Loan clearance certifacte genarated");
		}
		else
		{
			System.out.println("Pyment failed. Loan not cleared");
		}
	}
}
class PymentFactory
{
	static Pyment getPymentObject(int choice)
	{
		Pyment p=null;
		if(choice==1)
		{
			 p=new UPIPyment();
		}
		else if(choice==2)
		{
			 p=new CreditCardPyment();
		}
		else if(choice==3)
		{
			 p=new CryptoPyment();
		}
		else
		{
			System.out.println("Invalid choice");
			System.exit(0);
		}
		
		return p;
		
		
	}
}