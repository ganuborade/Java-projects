package collectionex;

public class GeniricsDemo 
{
	public static void main(String[] args)
	{
		Employee e=new Employee("Guru",45000);
		Student s=new Student("Abhi",22);
		//Process <Employee>p=new Process(e);
		Process <Student>p=new Process(s);
		p.run();
	}
}
class Process <T> //it is called generics type ..used in colllcetion..if we dont know the object yhen use
{
	//Employee obj;
	T obj;
	
	public Process(T obj) 
	{
		this.obj = obj;
	}

	public void run() {
		((Employee) obj).displayDeailts();		
	}

}
class Employee
{
	String name;
	double sal;
	
	public Employee(String name,double sal) 
	{
		
		this.name = name;
		this.sal = sal;
	}
	
	public void displayDeailts()
	{
		System.out.println("Name: "+name);
		System.out.println("Salaray: "+sal);
	}
	
}
class Student
{
	String name;
	double age;
	
	public Student(String name, double age) 
	{
		super();
		this.name = name;
		this.age = age;
	}

	public void displayDeailts()
	{
		System.out.println("Name: "+name);
		System.out.println("Age: "+age);
	}
	
}