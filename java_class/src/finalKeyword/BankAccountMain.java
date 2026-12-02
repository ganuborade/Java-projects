package finalKeyword;
import java.util.Scanner;
public class BankAccountMain {
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		String accountHolder1=sc.nextLine();
		String accountNumber1=sc.nextLine();
		double balance1=sc.nextInt();
		double dailyLimit1=sc.nextInt();
		sc.nextLine();
		String accountHolder2=sc.nextLine();
		String accountNumber2=sc.nextLine();
		double balance2=sc.nextInt();
		double dailyLimit2=sc.nextInt();
		sc.close();
	}

}
class BankAccount
{
	private String accountHolder;
	private String accountNumber;
	private double balance;
	private double dailyLimit;
	
	public void setAccountHolder(String accountHolder) {
		this.accountHolder = accountHolder;
	}
	
	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}
	
	public void setBalance(double balance) {
		if(balance>0)
		{
			
			this.balance = balance;
		}
	}
	
	public void setDailyLimit(double dailyLimit) {
		if(dailyLimit>=0)
		{
			
			this.dailyLimit = dailyLimit;
		}
	}
	
	public String getAccountHolder() {
		return accountHolder;
	}
	
	public String getAccountNumber() {
		return accountNumber;
	}
	
	public double getBalance() {
		return balance;
	}
	
	public double getDailyLimit() {
		return dailyLimit;
	}
	
	public void deposite(double amount)
	{
		if(amount>=0)
		{
			balance+=amount;
		}
	}
	public void withdrow(double amount)
	{
		if(amount<=balance&&amount<=dailyLimit)
		{
			balance-=amount;
		}
	}

	public void transfer(BankAccount target,double amount)
	{
		if(amount<=balance&&amount<=dailyLimit)
		{
			balance-=amount;
			target.deposite(amount);
		}
	}
	public void printDetails()
	{
		System.out.println("Account Holder: "+accountHolder+" Account Number: "+accountNumber+" Balance: "+balance+" DailyLimit: "+dailyLimit);
		}
}