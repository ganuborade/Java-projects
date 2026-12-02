package com.HashMap;

import java.util.HashMap;
import java.util.Map;

public class SwapKeyValue
{
	public static void main(String[] args) 
	{
		
		
		HashMap<String,Integer> input=new HashMap<String,Integer> ();
		input.put("One", 1);
		input.put("two", 2);
		input.put("three", 3);
		
		HashMap<Integer,String> output=new HashMap<Integer,String> ();
		
		for(Map.Entry<String,Integer> it:input.entrySet())
		{
			output.put(it.getValue(), it.getKey());
		}
		
		System.out.println(output);
		
	}	
}
	
