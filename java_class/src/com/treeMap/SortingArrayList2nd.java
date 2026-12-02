package com.treeMap;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;

public class SortingArrayList2nd 
{
	public static void main(String[] args) {
		
		ArrayList<Integer> list=new ArrayList<Integer>(Arrays.asList(12,34,15,10,31));
		
//		Collections.sort(list,new MyComparator());
		
		//Collections.sort(list,(s1,s2)->s2.length()-s1.length());
		System.out.println(list);
		
		ArrayList<String> list1=new ArrayList<String>(Arrays.asList("hi","hello","bye"));
		
		Collections.sort(list1,new MyComparatorForString());
		System.out.println(list1);

	}

}
class MyComparator implements Comparator<Integer>
{

	@Override
	public int compare(Integer o1, Integer o2) 
	{
		
		return o1-o2;
	}

	
	
}
class MyComparatorForString implements Comparator<String>
{

	@Override
	public int compare(String o1, String o2) 
	{
		
		return o1.length()-o2.length();
	}

	
	
}