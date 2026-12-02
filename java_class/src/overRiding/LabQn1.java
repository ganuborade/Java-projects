package overRiding;
import java.util.Scanner;
public class LabQn1 {
	
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		

		int choice=sc.nextInt();
		
		switch(choice)
		{
			case 1->
			{
				sc.nextLine();
				String name=sc.nextLine();
				int id=sc.nextInt();
				sc.nextLine();
				String department=sc.nextLine();
				int marks=sc.nextInt();
				Student s=new Student(name,id,department,marks);
				s.logIn();
				s.writeExam();
				s.display();
				s.logOut();
				
				
			}
				case 2->
				{
					sc.nextLine();
					String name=sc.nextLine();
					int id=sc.nextInt();
					sc.nextLine();
					String department=sc.nextLine();
					double salary=sc.nextDouble();
					Teacher t=new Teacher(name, id, department, salary);
					t.logIn();
					t.teachClass();
					t.display();
					t.logOut();
					
					
				}
					case 3->
					{
						sc.nextLine();
						String name=sc.nextLine();
						int id=sc.nextInt();
						sc.nextLine();
						String department=sc.nextLine();
						String role=sc.nextLine();
						Admin a=new Admin(name, id, department,role);
						a.logIn();
						a.manageSystem();
						a.display();
						a.logOut();
						
						
					}
					case 4->
					{
						sc.nextLine();
						String name=sc.nextLine();
						int id=sc.nextInt();
						sc.nextLine();
						String department=sc.nextLine();
						int bookHandled =sc.nextInt();
						Librerion l= new Librerion (name, id, department,bookHandled);
						l.logIn();
						l.issueBook();
						l.display();
						l.logOut();
						
						
					}
	
					default -> System.out.println("Invalid Choice");
		
		}
		
		sc.close();
	}
}
class User
{
	public String name;
	public int id;
	public String department;
	public User(String name, int id, String department) {
		
		this.name = name;
		this.id = id;
		this.department = department;
	}
	public void display()
	{
		System.out.println("Name: "+name);
		System.out.println("id: "+id);
		System.out.println("Department: "+department);
	}
	public void logIn()
	{
		System.out.println("user logged in");
	}
	
	public void logOut()
	{
		System.out.println("user logged Out");
	}
}

class Student extends User
{
	public int marks;

	public Student(String name, int id, String department, int marks) {
		super(name, id, department);
		this.marks = marks;
	}
	
	public void logIn()
	{
		System.out.println("Student logged in");
	}
	
	public void logOut()
	{
		System.out.println("Student logged Out");
	}
	
	public void writeExam()
	{
		System.out.println("Student Writing the exam");
		
	}
	
	public void display()
	{
		super.display();
		System.out.println("Marks : "+marks);
	}
		
}

class Teacher extends User
{
	public double salary;

	
	public Teacher(String name, int id, String department, double salary) {
		super(name, id, department);
		this.salary = salary;
	}
	
	public void logIn()
	{
		System.out.println("Teacher logged in");
	}
	
	public void logOut()
	{
		System.out.println("Teacher logged Out");
	}

	public void teachClass()
	{
		
		System.out.println("Teacher is teaching");
		
	}
	
	public void display()
	{
		super.display();
		System.out.println("Salary : "+salary);
	}
		
}
class Admin extends User
{
	public String role;

	
	public Admin(String name, int id, String department, String role) {
		super(name, id, department);
		this.role = role;
	}
	
	public void logIn()
	{
		System.out.println("Admin logged in");
	}
	
	public void logOut()
	{
		System.out.println("Admin logged Out");
	}
	public void manageSystem()
	{
		
		System.out.println("Admin is managing System ");
		
	}
	
	public void display()
	{
		super.display();
		System.out.println("Role : "+role);
	}
		
}
class Librerion extends User
{
	public int bookHandled;

	public Librerion(String name, int id, String department, int bookHandled) {
		super(name, id, department);
		this.bookHandled = bookHandled;
	}
	
	public void logIn()
	{
		System.out.println("Librerion logged in");
	}
	
	public void logOut()
	{
		System.out.println("Librerion logged Out");
	}
	public void issueBook()
	{
		
		System.out.println("Librerion is issuing the book");
		
	}
	
	public void display()
	{
		super.display();
		System.out.println("Books Handeled : "+bookHandled);
	}
		
}