package exceptionhandlnig;
import java.util.*;
public class BankAccount {
	public static void main(String[] args) throws InsufficientBalanceException {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter account number:");
		String accountNumber=sc.nextLine();
		
		System.out.println("Enter account holder name:");
		String accountHolderName=sc.nextLine();
		
		System.out.println("Enter balance:");
		double balance=sc.nextDouble();
		
		System.out.println("Enter amount to be withdraw");
		double amount=sc.nextDouble();
		
		BankException b=new BankException(accountNumber,accountHolderName,balance);
		b.withdrow(amount);
		
	}

}
class BankException
{
	public String accountNumber;
	public String accountHolderName;
	public double balanace;
	public BankException(String accountNumber, String accountHolderName, double balanace) {
		
		this.accountNumber = accountNumber;
		this.accountHolderName = accountHolderName;
		this.balanace = balanace;
	}
	public void withdrow (double amount) throws InsufficientBalanceException
	{
		if(amount<=0)
		{
			throw new InsufficientBalanceException("Invalid withdrwal amount!");
			
		}
		else if(amount>balanace)
		{
			throw new InsufficientBalanceException("Insufficient balance!");
		}
		else
		{
			System.out.println("withrwal of "+amount+" is succsessful!");
		}
			
	}
	
	public void deposite(double amount) throws InsufficientBalanceException
	{
		if(amount<=0)
		{
			throw new InsufficientBalanceException("Invalid deposite amount!");
		}
		else
		{
			System.out.println("Amount of "+amount+" deposited succsesfully!");
		}
	}
	
	
}
class InsufficientBalanceException extends Exception
{
	public InsufficientBalanceException(String msg)
	{
		super(msg);
	}
}