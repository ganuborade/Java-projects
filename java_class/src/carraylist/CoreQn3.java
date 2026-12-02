package carraylist;

import java.util.ArrayList;

public class CoreQn3 
{

	public static void main(String[] args) 
	{
		EmployeeManagment m=new EmployeeManagment();
		m.addEmployee(new Employee(401,"kiran",23,"development"));
		m.addEmployee(new Employee(435,"varun",29,"testing"));
		m.addEmployee(new Employee(423,"charan",35,"hr"));
		m.addEmployee(new Employee(412,"sharan",40,"admin"));
		
		System.out.println("All employee list: ");
		m.printAllEmployees();
		
		m.removeEmployeesBybDepartment("hr");
		System.out.println("After removing hr dept employees: ");
		m.printAllEmployees();
		
		System.out.println("Employees abhove age of 30: ");
		for(Employee e: m.getEmployeesAboveAge(30))
		{
			System.out.println(e);
		}
		
		
		System.out.println("Afetr sorting the employees list is:");
		for(Employee e: m.sortEmployeeById())
		{
			System.out.println(e);
		}
		
	}
}
class EmployeeManagment
{
	public ArrayList<Employee> list=new ArrayList<Employee>();
	
	public void addEmployee(Employee e)
	{
		list.add(e);
	}
	
	public void removeEmployeesBybDepartment(String dept)
	{
		for(int i=0;i<list.size();i++)
		{
			if(list.get(i).department.equals(dept))
			{
				list.remove(i);
				break;
			}
		}
	}
	
	public ArrayList<Employee> getEmployeesAboveAge(int age)
	{
		ArrayList<Employee> temp=new ArrayList<Employee>();
		
		for(int i=0;i<list.size();i++)
		{
			if(list.get(i).age>age)
			{
				temp.add(list.get(i));
			}
		}
		return temp;
	}
	
	
	public ArrayList<Employee> sortEmployeeById()
	{
		
		ArrayList <Employee>tempn=new ArrayList<Employee>();
		
		for(int cycle=0;cycle<list.size()-2;cycle++)
		{
			for(int i=0;i<list.size()-2;i++)
			{
				
				if(list.get(i+1).empId<list.get(i).empId)
				{
					Employee temp=list.get(i);
					list.set(i,list.get(+1));
					list.set(i+1, temp);
				}
			}
			
		}
		
		return tempn;
	}
	
	public void printAllEmployees()
	{
		for(Employee r:list)
		{
			System.out.println(r);
		}
	}
	
}
class Employee
{
	int empId;
	String empName;
	int age;
	String department;
	public Employee(int empId, String empName, int age, String department) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.age = age;
		this.department = department;
	}
	
	public String toString() 
	{
		return "Employee [empId=" + empId + ", empName=" + empName + ", age=" + age + ", department=" + department
				+ "]";
	}
	
	
}