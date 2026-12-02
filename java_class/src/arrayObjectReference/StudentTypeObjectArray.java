package arrayObjectReference;
import java.util.Scanner;
public class StudentTypeObjectArray {

	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number of student: ");
		Student a[]=new Student[sc.nextInt()];
		sc.nextLine();
		System.out.println("Enter student details one by name,age,percentage and department: ");
		for(int i=0;i<a.length;i++)
		{
			
			String name=sc.nextLine();
			int age=sc.nextInt();
			double percentage=sc.nextDouble();
			sc.nextLine();
			String dept=sc.nextLine();
			a[i]=new Student(name,age,percentage,dept);
		}
		
		for(int i=0;i<a.length;i++)
		{
			if(a[i].dept.equals("cse"))
			{
				a[i].display();
			}
		}
		
	}
}
class Student
{
	String name;
	int age;
	double percentage;
	String dept;
	public Student(String name, int age, double percentage, String dept) {
		
		this.name = name;
		this.age = age;
		this.percentage = percentage;
		this.dept = dept;
	}
	
	public void display()
	{
		System.out.println();
		System.out.println("Student name: "+name);
		System.out.println("student age: "+age);
		System.out.println("Student percentage: "+percentage);
		System.out.println("Student pepartment: "+dept);
	}
}	