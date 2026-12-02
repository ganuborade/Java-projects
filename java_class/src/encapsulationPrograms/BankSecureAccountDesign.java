package encapsulationPrograms;
import java.util.Scanner;
public class BankSecureAccountDesign {
	
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("---");
		String accountNumber=sc.nextLine();
		double balance=sc.nextDouble();
		double depositAmount=sc.nextDouble();
		double withdrowAmount1=sc.nextDouble();
		double withdrowAmount2=sc.nextDouble();
		
		mobileApp m=new mobileApp(accountNumber,balance);
		m.deposit(depositAmount);
		m.withdrow(withdrowAmount1);
		m.withdrow(withdrowAmount2);
		System.out.println("Curent Balance "+m.getBalance());
		
		sc.close();
	}

}
class BankAccount
{
	private String  accountNumber;
	private double balance;
	public BankAccount(String accountNumber, double balance) {
		
		this.accountNumber = accountNumber;
		this.balance = balance;
	}
	
	public void deposit(double amount)
	{
		if(amount>0)
		{
			balance=balance+amount;
			System.out.println("Deposit of "+amount+" is done successfully");
		}
		else
		{
			System.out.print("Invalid deposit Amount");
		}
	}
	
	public void withdrow(double amount)
	{
		if(balance>0&&amount>0)
		{
			balance=balance-amount;
			System.out.println("Withdrwal of "+amount+" is successfully");
		}
		else
		{
			System.out.println("Invalid withdrwal amount Or It must be Grater than zero");
		}
	}

	public double getBalance() {
		return balance;
	}
	
	public void setBalance(double balance)
	{
		this.balance=balance;
	}

	public String getAccountNumber()
	{
		return accountNumber;
	}
	
	
	
}
class mobileApp extends BankAccount
{

	public mobileApp(String accountNumber, double balance) {
		super(accountNumber, balance);
	}
	
	public void withdrow(double amount)
	{
		if(amount>25000)
		{
			System.out.println("Daily limit execed");
		}
		else
		{
			super.withdrow(amount);
		}
	}
}
