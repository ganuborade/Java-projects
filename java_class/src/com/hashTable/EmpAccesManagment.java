package com.hashTable;

import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Objects;

public class EmpAccesManagment
{
	public static void main(String[] args) 
	{
		Hashtable<Integer,Employee> ht=new Hashtable<>();
		try
		{
			ht.put(201, new Employee(201,"Ramesh",45000));
			ht.put(202, new Employee(202,"Priya",62000));
			ht.put(203, new Employee(203,"Arjun",55000));
			ht.put(204, new Employee(204,"Divya",70000));
			ht.put(205, new Employee(205,"Nikhil",48000));
			
		Enumeration<Employee> en=ht.elements();
			
			while(en.hasMoreElements())
			{
				Employee e=en.nextElement();
				
				System.out.println(e);
			}
		
			System.out.println();
			System.out.println("after modifing salary by 10 percent whos salary > 50000  ");
			System.out.println();
			en=ht.elements();///re initiolizing beacuse above cursor is reached the last
			while(en.hasMoreElements())
			{
				Employee e=en.nextElement();
				if(e.salary<50000)
				{
					e.salary=e.salary+(e.salary*0.1);	
				}
				System.out.println(e);
			}
			
			
			
			en=ht.elements();///re initiolizing beacuse above cursor is reached the last
			while(en.hasMoreElements())
				{
					Employee e=en.nextElement();
					if(e.salary>65000)
					{
						ht.remove(e.empId);
					}
				}
			System.out.println("After removnig employee whose sal>65000 ");
			System.out.println();
			en=ht.elements();
			while(en.hasMoreElements())
			{
				Employee e=en.nextElement();
				System.out.println(e);
			}
			
			System.out.println("202 emp details is");
			System.out.println(ht.get(202));
	
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}

}
class Employee
{
	int empId;
	String empName;
	double salary;
	
	public Employee(int empId, String empName, double salary) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.salary = salary;
	}

	
	public String toString() {
		return "Employee [empId=" + empId + ", empName=" + empName + ", salary=" + salary + "]";
	}

	
	public int hashCode() {
		return Objects.hash(empId, empName, salary);
	}

	
	public boolean equals(Object obj) {
		
		Employee other = (Employee) obj;
		return empId == other.empId && Objects.equals(empName, other.empName)
				&& Double.doubleToLongBits(salary) == Double.doubleToLongBits(other.salary);
	}
	
	
}