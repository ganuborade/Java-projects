package com.HashSet;

import java.util.HashSet;

public class SampleHashSet 
{
	public static void main(String[] args) 
	{
		HashSet<String> hs=new HashSet<String>();
		
		
		hs.add("Apple");
		hs.add("chery");
		hs.add("banana");
		hs.add("Mengo");
		hs.add("Greps");
		hs.add("Apple");
		
		System.out.println(hs);
	}

}
