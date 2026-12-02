package com.identityhashMap;


import java.util.IdentityHashMap;
import java.util.Objects;

public class Demo 
{
	public static void main(String[] args) {
		
		IdentityHashMap<String,Integer> map=new IdentityHashMap<String,Integer>();
		String s1=new String("Akshay");
		String s2=new String("Akshay");//using HashMap only one ket value is createdex ( Akshay 102)
		map.put(s1, 101);
		map.put(s2, 102);
		
		System.out.println(map);
	}

}
class Student
{
	String name;
	int age;
	@Override
	public int hashCode() {
		return Objects.hash(age, name);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Student other = (Student) obj;
		return age == other.age && Objects.equals(name, other.name);
	}
	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + "]";
	}
	
}