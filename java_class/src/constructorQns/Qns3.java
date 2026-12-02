package constructorQns;
import java.util.Scanner;
public class Qns3 {
	public static void main(String[] args) {
		Scanner sc=new Scanner (System.in);
		System.out.println("enter the student name,marks1,marks2 and marks 3 one by one: ");
		String name=sc.nextLine();
		double marks1=sc.nextDouble();
		double marks2=sc.nextDouble();
		double marks3=sc.nextDouble();
		Student s=new Student(name,marks1,marks2,marks3);
		
		
		s.display();
		sc.close();
		
	}

}
class Student{
	
	String name;
	double marks1;
	double marks2;
	double marks3;
	public Student(String name, double marks1, double marks2, double marks3) {
		
		this.name = name;
		this.marks1 = marks1;
		this.marks2 = marks2;
		this.marks3 = marks3;
	}
	
	public double calcuMarks() {
		return (marks1+marks2+marks3);
	}
	public double calcuAvg() {
		return (calcuMarks()/3);
	}
	public void display() {
		System.out.println("Total Marks is "+calcuMarks());
		System.out.printf("the Avg is: %.2f %%",calcuAvg());
		
	}
	
}