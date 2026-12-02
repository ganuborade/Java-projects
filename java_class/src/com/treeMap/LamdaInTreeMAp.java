package com.treeMap;
import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;

public class LamdaInTreeMAp 
{
	public static void main(String[] args) 
	{  
		//TreeMap<String,Integer> tm=new TreeMap<String,Integer> ((o1,o2)->o1.length()-o2.length());
		//treemap is alredy sorted in asending order/////using length pf string asecding oredr
//		Comparator<String> cmp=(o1,o2)->();
				
		TreeMap<String,Integer> tm=new TreeMap<String,Integer> ();
				
		tm.put("Three",300);
		tm.put("One",100);
		tm.put("Four",400);
		tm.put("Two",200);
		
		for(Map.Entry<String, Integer> e:tm.entrySet())
		{
			System.out.println(e);
		}
		
		System.out.println(tm);
	}

}
