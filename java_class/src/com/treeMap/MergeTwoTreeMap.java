package com.treeMap;

import java.util.Map;
import java.util.TreeMap;

public class MergeTwoTreeMap 
{
	public static void main(String[] args) {
		
		TreeMap<String,Integer> map1=new TreeMap<>();
		map1.put("A", 5);
		map1.put("B", 10);
		
		
		TreeMap<String,Integer> map2=new TreeMap<>();
	
		map2.put("B", 15);
		map2.put("C", 20);
	
		for(Map.Entry<String, Integer > e : map2.entrySet())
		{
			map1.put(e.getKey(),map1.getOrDefault(e.getKey(), 0) + e.getValue());
		}
		
		System.out.println(map1);
	}

}
