package com.java8;
import java.util.Optional;//without oprional null pointer exception
public class OptionalClassdemo 
{
	public static void main(String[] args) 
	{
//		String name=null;
//		Optional <String>opt=Optional.ofNullable(name);
//		System.out.println("Name is: "+opt.orElse("Name object is null or empty"));
		
		Student std=new Student("deva",22);
		Optional <Student>opt=Optional.ofNullable(std);
		System.out.println("Name is: "+opt.orElse(new Student("Default",0)).name);
	}
}
class Student
{
	String name;
	int age;
	public Student(String name, int age) {
		super();
		this.name = name;
		this.age = age;
	}
	
}