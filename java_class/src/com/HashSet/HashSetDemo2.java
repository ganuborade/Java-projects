package com.HashSet;

import java.util.HashSet;

public class HashSetDemo2 {
	public static void main(String[] args) {
		
	
		HashSet<Integer> s1=new HashSet<Integer>();
		
		

		s1.add(1);
		s1.add(2);
		s1.add(3);
		s1.add(4);
	
		HashSet<Integer> s2=new HashSet<Integer>();
		
		s2.add(3);
		s2.add(4);
		s2.add(5);
		s2.add(6);
		
		HashSet<Integer> intersection=new HashSet<Integer>();
		
		for(Integer e:s1)
		{
			if(s2.contains(e))
			{
				intersection.add(e);
			}
		}
		
		s1.remove(s2);
		System.out.println(s1);
	}
}
