package linkedListEx;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Scanner;

public class Labqs2
{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		
		LinkedList<Student> students=new LinkedList<Student>(
		Arrays.asList(new Student(105, "nilam", 68),new Student(104, "garu", 40),new Student(101, "Arjun", 98),new Student(102, "Ram", 75),new Student(103, "Sita", 80)));
		
//		for(Student s: students)
//		{
//			
//			System.out.println("Student id: "+s.getId());
//			System.out.println("Student name: "+s.getName());
//			System.out.println("Student marks: "+s.getMarks());
//			
//			System.out.println("========================");
//		}
		double sum=0;
		for(int i=0;i<students.size();i++)
		{
			
				sum+=students.get(i).getMarks();
			
		}
		System.out.println("Avg of marks is :"+sum/students.size());
	}

	
}


class Student
{
	private int id;
	private String name;
	private double marks;
	public Student(int id, String name, int marks) {
		
		this.id = id;
		this.name = name;
		this.marks = marks;
	}
	
	public String toString() {
		return "Student [ id = " + id + ", name = " + name + ", Marks = " + marks + "]";
	}
	
	public int getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public double getMarks() {
		return marks;
	}
	
	
}