package inheritance;
import java.util.Scanner;
public class Qns3 {
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		
		String name=sc.nextLine();
		int id=sc.nextInt();
		double salary=sc.nextDouble();
		double bonus=sc.nextDouble();
		
		Bonus e=new Bonus(name,id,salary,bonus);
		e.calculateSalary();
		e.display();
		sc.close();
	}

}
class Employee 
{
	public String name;
	public int id;
	public double salary;
	public Employee(String name, int id, double salary) {
		
		this.name = name;
		this.id = id;
		this.salary = salary;
	}
	public void display()
	{
		System.out.println("Name "+name );
		System.out.println("id "+id );
		System.out.println("salary "+calculateSalary() );
	}
	
	public double calculateSalary()
	{
		return salary;
	}
}

class Bonus extends Employee
{
	public double bonus;
	public Bonus(String name,int id,double salary,double bonus)
	{
		super(name,id,salary);
		this.bonus=bonus;
	}
	public void display()
	{
		super.display();
	}
	
	public double calculateSalary()
	{
		return salary+bonus;
	}
}