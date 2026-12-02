package interface1;

public class PymentProgram {
	public static void main(String[]args)
	{
		
		CreditCard cc=new CreditCard(10000);
		DebitCard dd=new DebitCard(8000);
		UPI upi=new UPI(5000);
		
		System.out.println("Credit card oprations");
		cc.generateOTP();
		cc.pay(500);
		cc.checkBalance();
		System.out.println("Debit card oprations");
		dd.generateOTP();
		dd.pay(1000);
		dd.checkBalance();
		System.out.println("UPI oprations");
		
		
		upi.pay(200);
		upi.checkBalance();
		
	}

}
interface PaymentMethod
{
	void pay(double amount);
	void checkBalance();
}
interface OTPVerification
{
	void generateOTP();
}
class CreditCard implements PaymentMethod,OTPVerification
{
	public double balance;
	
	public CreditCard(double balance) {
		
		this.balance = balance;
	}
	public void generateOTP()
	{
		System.out.println("OTP generated for credit card transaction");
	}
	public void pay(double amount)
	{
		if(amount<=balance)
		{
			System.out.println("Pyment succesfull using credit card");
			balance-=amount;
			System.out.println("Reaming balance: "+balance);
		}
		else
		{
			System.out.println("Insufficient Balance");
		}
	}
	public void checkBalance()
	{
		System.out.println("Credit card balance: "+balance);
	}
	
	
}
class DebitCard implements PaymentMethod,OTPVerification
{
	public double balance;
	
	public DebitCard(double balance) {
		
		this.balance = balance;
	}
	public void generateOTP()
	{
		System.out.println("OTP generated for Debit card transaction");
	}
	public void pay(double amount)
	{
		if(amount<=balance)
		{
			System.out.println("Pyment succesfull using Debit card");
			balance-=amount;
			System.out.println("Reaming balance: "+balance);
		}
		else
		{
			System.out.println("Insufficient Balance");
		}
	}
	public void checkBalance()
	{
		System.out.println("Debit card balance: "+balance);
	}
	
	
}
class UPI implements PaymentMethod
{
	public double balance;
	
	public UPI(double balance) {
		
		this.balance = balance;
	}
	
	public void pay(double amount)
	{
		if(amount<=balance)
		{
			System.out.println("Pyment succesfull using UPI ");
			balance-=amount;
			System.out.println("Reaming balance: "+balance);
		}
		else
		{
			System.out.println("Insufficient Balance");
		}
	}
	public void checkBalance()
	{
		System.out.println("UPI balance: "+balance);
	}
	
	
}
