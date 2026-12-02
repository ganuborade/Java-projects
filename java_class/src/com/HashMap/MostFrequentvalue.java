package com.HashMap;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class MostFrequentvalue
{
	public static void main(String[] args) 
	{
		String s="ABC XYZ ABC IJK XYZ ABC";
		
		HashMap<String,Integer> map=new HashMap<String,Integer> ();
		
		String [] arr=s.split(" ");
		for(String str : arr)
		{
			if(!map.containsKey(str))
			{
				map.put(str, 1);
			}
			else
			{
				map.put(str, map.get(str)+1);
			}
		}
	
		String maxKey="";
		Integer maxvalue=0;

		for(Map.Entry<String, Integer> entry : map.entrySet())
		{
			if(entry.getValue()>maxvalue)
			{
				maxKey=entry.getKey();
				maxvalue=entry.getValue();
			}
		}
		
		System.out.println("Max reapeated key is : "+maxKey+" reapited "+maxvalue+"  times");
		
	}

}
