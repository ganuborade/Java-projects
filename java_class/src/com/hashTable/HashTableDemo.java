package com.hashTable;

import java.util.Hashtable;

public class HashTableDemo 
{
	public static void main(String[] args)
	{
		Hashtable<Integer,Student1> ht=new Hashtable<>();
		
//		ht.put(101, "Virat");
//		ht.put(102, "Rohit");
		//ht.put(101, "Rohit");//if we put same key id so previous value removed and new value added and result is not error
		
		
		ht.put(101, new Student1("Virat",35));//for better output ids must be unique
//		ht.put(102, new Student("rohit",36));if we put same key id so previous value removed and new value added and result is not error
		ht.put(102, new Student1("rohit",38));
		
		System.out.println(ht);
		
	}

}
record Student1(String name,int age)
{
	
}