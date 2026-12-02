package com.treeset;


import java.util.Objects;
import java.util.TreeSet;

public class TreeeSetEmp 
{
	public static void main(String[] args) 
	{
		TreeSet<Emp> set=new TreeSet<>((o1,o2)->
		{
		
		if(o1.sal==o2.sal)
		{
			return o1.id-o2.id;
		}
		 return (int)(o1.sal-o2.sal);
		});
		
		set.add(new Emp(101, "Puja", 4000));
		set.add(new Emp(102, "hari", 6000));
		set.add(new Emp(103, "ram", 7000));
		set.add(new Emp(104, "syam", 6000));
		set.add(new Emp(101, "rockya", 10000));
		
		
		System.out.println(set);
		System.out.println(set.first());
		System.out.println(set.last());
		
		
		
	}
}
class Emp
{
	int id;
	String name;
	double sal;
	public Emp(int id, String name, double sal) {
		super();
		this.id = id;
		this.name = name;
		this.sal = sal;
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
		return "Emp [id=" + id + ", name=" + name + ", sal=" + sal + "]";
	}
	
}