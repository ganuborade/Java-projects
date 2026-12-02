package upcasting;
import java.util.Scanner;
public class PaymentQn 
{
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		PaymentProccesor pp=new PaymentProccesor();
		//Cardpayment p=new Cardpayment();
		//UpiPayment p=new UpiPayment();
		//CashPayment p=new CashPayment();
		netbankingPayment p=new netbankingPayment();
		pp.proccesPayment(p);
		
		
		sc.close();
	}
} 
class Payment
{
	void pay()
	{
		
	}
}
class Cardpayment extends Payment
{
	void pay()
	{
		System.out.println("Payment done using card");
	}
	void enterPin()
	{
		System.out.println("PIN verified for card");
	}
	

}
class UpiPayment extends Payment
{
	void pay()
	{
		System.out.println("Payment done using Upi");
	}
	void scanQrCode()
	{
		System.out.println("QR code scanned");
	}
}
class CashPayment extends Payment
{
	void pay()
	{
		System.out.println("Payment done using cash");
	}
	void countCash()
	{
		System.out.println("Cash counted succsesfully");
	}
}
class netbankingPayment extends Payment
{
	void pay()
	{
		System.out.println("Payment done using net banking");
	}
	void loginBank()
	{
		System.out.println("Loged in into bank");
	}
}
class PaymentProccesor 
{
	void proccesPayment(Payment p)
	{
		p.pay();
		if(p instanceof Cardpayment)
		{
			((Cardpayment) p).enterPin();
		}
		else if(p instanceof UpiPayment)
		{
			((UpiPayment) p).scanQrCode();
		}
		else  if(p instanceof CashPayment)
		{
			((CashPayment) p).countCash();
		}
		else  if(p instanceof netbankingPayment)
		{
			((netbankingPayment) p).loginBank();
		}
		else
		{
			System.out.println("Invali input");
		}
	}
}