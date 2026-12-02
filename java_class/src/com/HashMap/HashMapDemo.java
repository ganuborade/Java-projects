package com.HashMap;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

public class HashMapDemo 
{
	public static void main(String[] args) 
	{
		HashMap<Integer,Student> hm=new HashMap<Integer,Student>();
		hm.put(101, new Student(101,"Rahul",8));
		hm.put(102, new Student(102,"Priya",4));
		hm.put(103, new Student(103,"Arjun",10));
		hm.put(104, new Student(104,"Sneha",2));
		hm.put(105, new Student(105,"Kiran",6));
		hm.put(106, new Student(106,"Anjali",3));
		hm.put(107, new Student(107,"Rohit",9));
		hm.put(108, new Student(108,"Mina",5));
		
		Student s=hm.get(104);
		s.attendanceDays=s.attendanceDays+3;
		System.out.println(hm.get(104));

		ArrayList<Student> al=new ArrayList<>(hm.values());///intilize constractor with collection object
		
		for(Student ss:al)
		{
			if(ss.attendanceDays<5)
			{
				hm.remove(ss.id);
			}
		}
		
		System.out.println("after removing less then 6 attendancedays");
		System.out.println(hm);
	}

}
class Student
{
	int id;
	String name;
	int attendanceDays;
	public Student(int id, String name, int attendanceDays) {
		
		this.id = id;
		this.name = name;
		this.attendanceDays = attendanceDays;
	}

	public int hashCode() {
		return Objects.hash(attendanceDays, id, name);
	}
	
	public boolean equals(Object obj) {
		
		Student other = (Student) obj;
		return attendanceDays == other.attendanceDays && id == other.id && Objects.equals(name, other.name);
	}

	
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", attendanceDays=" + attendanceDays + "]";
	}
	
	
}