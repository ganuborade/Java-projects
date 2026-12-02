package hasARelationaship;
import java.util.Scanner;
public class CompositionEx2 {
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		
		Customer customer1=new Customer("Ravi");
		Customer customer2=new Customer("Anu");
		Customer customer3=new Customer("Sonu");
		Bank sbi=new Bank(customer1,customer2,customer3);
		PhonePay p=new PhonePay(sbi);
		p.withdrowMoney(customer1, 200);
		System.out.println("Balance: "+customer1.getAccount().getBalance());
		sc.close();
	}

}
class BankAccount
{
	double balance;

	public BankAccount(double balance) {
		
		this.balance = balance;
	}
	public void deposite(double amount)
	{
		if(amount>0)
		{
			balance+=amount;
			System.out.println("Deposited: "+amount);
		}
		else
		{
			System.out.println("Invalid Deposite amount");
			System.exit(0);
		}
	}
	
	public void withdrow(double amount)
	{
		if(amount>0&&amount<=balance)
		{
			balance-=amount;
			System.out.println("Withdrowal: "+amount);
		}
		else
		{
			System.out.println("Invalid withdrow amount");
			System.exit(0);
		}
	}
	
	public double getBalance()
	{
		return balance;
	}
}
class Customer
{
	String name;
	BankAccount account;
	public Customer(String name) {
		
		this.name = name;
		this.account = new BankAccount(1000);
	}
	public String getName()
	{
		return name;
	}
	
	public BankAccount getAccount()
	{
		return account;
	}
	
}
class Bank
{
	Customer customer1;
	Customer customer2;
	Customer customer3;
	
	public Bank(Customer customer1, Customer customer2, Customer customer3) {
		
		this.customer1 = customer1;
		this.customer2 = customer2;
		this.customer3 = customer3;
		
	}
	public void showCustomers()
	{
		System.out.println("Custemer 1: "+customer1.getName());
		System.out.println("Custemer 2: "+customer2.getName());
		System.out.println("Custemer 3: "+customer3.getName());
	}
}
class PhonePay
{
	Bank bank;

	public PhonePay(Bank bank) {
		
		this.bank = bank;
	}
	public void withdrowMoney(Customer customer,double amount)
	{
		System.out.println("Using phonewPay..");
		customer.getAccount().withdrow(amount);
	}
}