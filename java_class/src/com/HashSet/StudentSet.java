package com.HashSet;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.TreeSet;

public class StudentSet 
{
	public static void main(String[] args) 
	{
		
//		HashSet<Student> set=new HashSet<>();
		TreeSet<Student> set=new TreeSet<>((o1,o2)->o1.roll-o2.roll);//override compareTo method
		
		set.add(new Student(11, "Puja", "me",6.6));
		set.add(new Student(12, "hari", "cse",4.5));
		set.add(new Student(13, "ram", "eee",5.5));
		set.add(new Student(12, "syam", "el",7.5));//duplicate roll so not consider
		set.add(new Student(15, "rockya", "cse",9.3));
		System.out.println(set);
		
//		Iterator<Student> itr=set.iterator();
//		while(itr.hasNext())
//		{
//			Student s=itr.next();
//			if(s.cgpa<6.5)
//			{
//				itr.remove();
//			}
//		}
//		System.out.println(set);
//		int count=0;
//		for(Student s:set)
//		{
//			if(s.branch.equals("cse"))
//			{
//				count++;
//			}
//		}
//		System.out.println(count);
//		int count1=0;
//		for(Student s:set)
//		{
//			if(s.cgpa>8.0)
//			{
//				count1++;
//			}
//		}
//		System.out.println(count1);
//		
//		int count2=0;
//		for(Student s:set)
//		{
//			if(s.roll==12)
//			{
//				count1=1;break;
//			}
//		}
//		
//		System.out.println(count2==1);
//		System.out.println(set);
	}

}
class Student 
{
	int roll;
	String name;
	String branch;
	double cgpa;
	public Student(int roll, String name, String branch, double cgpa) {
		super();
		this.roll = roll;
		this.name = name;
		this.branch = branch;
		this.cgpa = cgpa;
	}
	@Override
	public String toString() {
		return "Student [roll=" + roll + ", name=" + name + ", branch=" + branch + ", cgpa=" + cgpa + "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(roll);
	}
	@Override
	public boolean equals(Object obj) {
		
		Student other = (Student) obj;
		return this. roll == other.roll;
	}
	
	
}