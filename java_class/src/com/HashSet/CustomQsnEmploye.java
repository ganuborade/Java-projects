package com.HashSet;

import java.util.HashSet;
import java.util.Objects;

public class CustomQsnEmploye 
{
	public static void main(String[] args) 
	{
		HashSet<Emp> set=new HashSet<>();
		
		set.add(new Emp(101, "Puja", "hr"));
		set.add(new Emp(102, "hari", "sales"));
		set.add(new Emp(103, "ram", "production"));
		set.add(new Emp(104, "syam", "development"));
		set.add(new Emp(101, "rockya", "hr"));
		
		System.out.println(set);		
	}
}
class Emp
{
	int id;
	String name;
	String dept;
	public Emp(int id, String name, String dept) {
		super();
		this.id = id;
		this.name = name;
		this.dept = dept;
	}
	@Override
	public int hashCode() {
		return Objects.hash(id);
	}
	@Override
	public boolean equals(Object obj) {
		
		Emp other = (Emp) obj;
		return this.id == other.id ;
	}
	@Override
	public String toString() {
		return "Emp [id=" + id + ", name=" + name + ", dept=" + dept + "]";
	}
	
}