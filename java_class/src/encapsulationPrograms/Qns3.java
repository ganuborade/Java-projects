package encapsulationPrograms;
import java.util.Scanner;
public class Qns3 {
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("--");
		int id=sc.nextInt();
		sc.nextLine();
		String name=sc.nextLine();
		double salary=sc.nextDouble();
		double inSalary=sc.nextDouble();
		
		HrDepartment h=new HrDepartment(id,name,salary);
		h.setsalary(inSalary);
		h.display();
		sc.close();
	}

}
class Employee
{

	private int id;
	private String name;
	private double salary;
	public Employee(int id, String name, double salary) {
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	public int getId() {
		return id;
	}
	
	public String getName() {
		return name;
	}
	
	public double getSalary() {
		return salary;
	}
	public void setSalary(double newsalary) {
		if(newsalary>0)
		{
			this.salary = newsalary;
		
		}
		else
		{
			System.out.println("invalid salary");
		}
	}
	
	public void display()
	{
		System.out.println("Employee ID  : "+id);
		System.out.println("Employee Name: "+name);
		System.out.println("Salary       : "+salary);
	}
	
	
}
class HrDepartment extends Employee
{
	public HrDepartment(int id, String name, double salary) {
		super(id,name,salary);
	}
	
	public void setsalary(double newsalary)
	{
		if(newsalary>1.5*getSalary())
		{
			System.out.println("Increment Limit exceded");
			
		}
		else
		{
			super.setSalary(newsalary);;
		}
	}
}