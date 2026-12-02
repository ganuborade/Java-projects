package com.treeMap;

import java.util.Map;
import java.util.TreeMap;

public class TreeMapdemo 
{
	public static void main(String[] args) 
	{  
		TreeMap<Integer,String> tm=new TreeMap<Integer,String> ((o1,o2)->o1.compareTo(o2));
		//treemap is alredy sorted in asending order
		tm.put(3, "three");
		tm.put(1, "One");
		tm.put(4, "Four");
		tm.put(2, "Two");
		
		for(Map.Entry<Integer, String> e:tm.entrySet())
		{
			System.out.println(e);
		}
		
		System.out.println(tm);
	}

}
