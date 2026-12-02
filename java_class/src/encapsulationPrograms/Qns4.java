package encapsulationPrograms;
import java.util.Scanner;
public class Qns4 {
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("--");
		int id=sc.nextInt();
		sc.nextLine();
		String name=sc.nextLine();
		int marks=sc.nextInt();
		int newmarks=sc.nextInt();
		
		ExamPortal e= new ExamPortal(id,name,marks);
		e.setMarks(newmarks);
		
		
		
		sc.close();
		
	}

}
class StudentAccount
{
	private int id;
	private String name;
	private int marks;
	public StudentAccount(int id, String name, int marks) {
		
		this.id = id;
		this.name = name;
		this.marks = marks;
	}
	public int getId() {
		return id;
	}
	
	public String getName() {
		return name;
	}
	
	public int getMarks() {
		return marks;
	}
	public void setMarks(int newmarks) {
		if(newmarks>0&&newmarks<=100)
		{
			
			this.marks = newmarks;
			System.out.println("Marks updated succsefully");
			displayResult();
		}
		else
		{
			System.out.println("Invalid marks");
		}
	}
	
	public void displayResult()
	{
		System.out.println("Marks: "+marks);
	}
	
	
}
class ExamPortal extends StudentAccount
{

	public ExamPortal(int id, String name, int marks) {
		super(id, name, marks);
	}
	
	public void setMarks(int newmarks)
	{
		if(newmarks>100)
		{
			System.out.println("Marks can't Exceed 100");
		}
		else
		{
			super.setMarks(newmarks);
		
		}
	}
}
	