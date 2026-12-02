package com.hashTable;

import java.util.*;

public class StudentManagment 
{
	public static void main(String[] args) 
	{
		
		try
		{
			
		
			Hashtable<Integer,Student> ht=new Hashtable<Integer,Student>();
			
			ht.put(101, new Student(101,"rahul",82.8));
			ht.put(102, new Student(102,"Sneha",91.8));
			ht.put(103, new Student(103,"Kiran",72.8));
			ht.put(104, new Student(104,"Anjali",85.8));
			ht.put(105, new Student(105,"Vujay",70.8));
//			ht.remove(105);
			Student s=ht.get(102);
			
			s.percentage=s.percentage+5;
			
			Enumeration<Student> e=ht.elements();
			
			while(e.hasMoreElements())
			{
				
				System.out.println(e.nextElement());
//				Student s=e.nextElement();
//				if(s.studentId==103)
//				{
//					System.out.println(s);
//					break;
//				}
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		
	}

} 
class Student
{
	int studentId;
	String studentName;
	double percentage;
	public Student(int studentId, String studentName, double percentage) {
		super();
		this.studentId = studentId;
		this.studentName = studentName;
		this.percentage = percentage;
	}
	
	public String toString() {
		return "Student [studentId=" + studentId + ", studentName=" + studentName + ", percentage=" + percentage + "]";
	}
	
	public int hashCode() {
		return Objects.hash(percentage, studentId, studentName);
	}
	
	public boolean equals(Object obj) {
		
		Student other = (Student) obj;
		return Double.doubleToLongBits(percentage) == Double.doubleToLongBits(other.percentage)
				&& studentId == other.studentId && Objects.equals(studentName, other.studentName);
	}
	
}