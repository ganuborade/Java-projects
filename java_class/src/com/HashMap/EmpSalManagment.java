package com.HashMap;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;

public class EmpSalManagment
{
	public static void main(String[] args)
	{
		HashMap<Integer,Employee> hm=new HashMap<Integer,Employee>();
		hm.put(201, new Employee(201,"Amith",28000,"Development"));
		hm.put(202, new Employee(202,"Riya",45000,"Testing"));
		hm.put(203, new Employee(203,"john",32000,"Development"));
		hm.put(204, new Employee(204,"Kavya",29000,"HR"));
		hm.put(205, new Employee(205,"Surya",55000,"Development"));
		hm.put(206, new Employee(206,"Sneha",25000,"Testing"));
		hm.put(207, new Employee(207,"Ajay",40000,"HR"));
		hm.put(208, new Employee(208,"Divya",35000,"Development"));
//		
//		for(Employee emp:hm.values())
//		{
//			
//			if(emp.dept.equals("Development"))
//			{
//				
//				emp.salary=emp.salary*1.1;
//			}
//		}
		
		
//		ArrayList<Employee> list=new ArrayList<>(hm.values());
//		Iterator<Employee> itr=list.iterator();
//		while(itr.hasNext())
//		{
//			Employee emp=itr.next();
//			if(emp.dept.equals("Development"))
//			{
//				Employee mapEmp=hm.get(emp.id);
//				mapEmp.salary=mapEmp.salary*1.1;
//			}
//		}
//		System.out.println("After incresing salary by 10 percent");
//		System.out.println(hm);
		
		//this is useful i all use it above is very complex so use this
		for(Employee emp:new ArrayList<Employee>(hm.values()))
		{
			if(emp.salary<30000)
			{
				hm.remove(emp.id);
			}
		}
		
		System.out.println("After removing emp whose sal<30000   ");
		System.out.println(hm);
	}

}
class Employee
{
	int id;
	String name;
	double salary;
	String dept;
	public Employee(int id, String name, double salary, String dept) {
		
		this.id = id;
		this.name = name;
		this.salary = salary;
		this.dept = dept;
	}
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", salary=" + salary + ", dept=" + dept + "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(dept, id, name, salary);
	}
	@Override
	public boolean equals(Object obj) {
		
		Employee other = (Employee) obj;
		return Objects.equals(dept, other.dept) && id == other.id && Objects.equals(name, other.name)
				&& Double.doubleToLongBits(salary) == Double.doubleToLongBits(other.salary);
	}
	
}