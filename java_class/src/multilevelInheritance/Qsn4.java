package multilevelInheritance;
import java.util.Scanner;
public class Qsn4 {
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		String name=sc.nextLine();
		int age=sc.nextInt();
		double salary=sc.nextDouble();
		double bonus=sc.nextDouble();
		
		Manager m=new Manager(name,age,salary,bonus);
		
		m.display();
		sc.close();
	}

}
class Person 
{
	public String name;
	public int age;
	public Person(String name, int age) {
		
		this.name = name;
		this.age = age;
	}
	public void display()
	{
		System.out.println("Name : "+name);
		System.out.println("Age : "+age);
	}
}
class Employee extends Person
{
	public double salary;

	public Employee(String name, int age, double salary) {
		super(name, age);
		this.salary = salary;
	}
	
	public void displaySalary()
	{
		
		System.out.println("Salary : "+salary);
	}	
	public void display()
	{
		super.display();
		displaySalary();
	}
}
class Manager extends Employee
{
	public double bonus;

	public Manager(String name, int age, double salary, double bonus) {
		super(name, age, salary);
		this.bonus = bonus;
	}
	
	public void calculateSalary()
	{
		
		System.out.println("Total Salary : "+(salary+bonus));
	}
	
	public void display()
	{
		super.display();
		calculateSalary();
	}
}
	
