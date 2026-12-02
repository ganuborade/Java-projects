package com.HashMap;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class CommanEntyrIntwoMap 
{
	public static void main(String[] args) {
		
		HashMap<String,String> input1=new HashMap<String,String> ();
		input1.put("A", "Apple");
		input1.put("B", "Boy");
		input1.put("C", "cat");
		
		HashMap<String,String> input2=new HashMap<String,String> ();
		input2.put("A", "Apple");
		input2.put("B", "Bat");
		input2.put("D", "Dog");
		
//		Set<Map.Entry<String,String>> s1=input1.entrySet();
		
		//Set<Map.Entry<String,String>> s2=input2.entrySet();
		
		for(Map.Entry<String, String> entry:input1.entrySet())
		{
			if(input2.containsKey(entry.getKey()) && input2.get(entry.getKey()).equals(entry.getValue()))
			{
				System.out.println(entry);
			}
			
		}
	}

}
