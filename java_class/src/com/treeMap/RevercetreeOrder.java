package com.treeMap;

import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;

public class RevercetreeOrder {

	public static void main(String[] args) {
		TreeMap<Integer,String> tm=new TreeMap<Integer,String> (Collections.reverseOrder());
		
		tm.put(3, "three");
		tm.put(1, "One");
		tm.put(4, "Four");
		tm.put(2, "Two");
		
		for(Map.Entry<Integer, String> e:tm.entrySet())
		{
			System.out.println(e);
		}//option 2
		
		System.out.println(tm);//option 1
	}
}
