package exceptionhandlnig;
import java.util.*;
public class UnivercityExam {
	public static void main(String[] args)  
	{
		Scanner sc=new Scanner(System.in);
		
		try
		{
			
			System.out.println("Enter roll number: ");
			int roll=sc.nextInt();
			System.out.println("Enter name of student: ");
			sc.nextLine();
			String name=sc.nextLine();
			System.out.println("Enter student marks: ");
			int marks=sc.nextInt();
			Student s=new Student(roll,name,marks);
			s.setmarks(marks);
			System.out.println("Student name is: "+name);
			System.out.println("Student roll number is: "+roll);
			System.out.println("Student marks is: "+marks);
			System.out.println("Grade is: "+s.calculateGrade(marks));
		}
		catch(InvaliMarkException e)
		{
		    e.printStackTrace();
		}
		finally
		{
			System.out.println("Result processing completed");
		}
		
		sc.close();
		
	}
}
class Student
{
	public int roll;
	public String name;
	public int marks;
	public Student(int roll, String name, int marks) {
		
		this.roll = roll;
		this.name = name;
		this.marks = marks;
	}
	
	public void setmarks(int marks) throws InvaliMarkException
	{
		if(marks<0||marks>100)
		{
			throw new InvaliMarkException("Invalid marks ,marks must be 0 to 100");
		}
		else
		{
			this.marks=marks;
		}
	}
	
	public String calculateGrade(int marks) 
	{
		if(marks>90&&marks<100)
		{
			return "A+";
		}
		else if(marks>75&&marks<89)
		{
			return "A";
		}
		else if(marks>60&&marks<74)
		{
			return "B";
		}
		else if(marks>40&&marks<59)
		{
			return "C";
		}
		else
		{
			return "Its Fail,Better luck next time!";
		}
	}
	
	
}
class InvaliMarkException extends Exception
{
	public InvaliMarkException(String msg)
	{
		super(msg);
	}
}