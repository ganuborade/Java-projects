
package com.HashSet;

import java.util.HashSet;

public class UnionOftwoset
{
	public static void main(String[] args) 
	{
		HashSet<Integer> hs=new HashSet<Integer>();
		
		
		hs.add(1);
		hs.add(2);
		hs.add(3);
		hs.add(4);
	
		HashSet<Integer> hs2=new HashSet<Integer>();
		
		
		hs2.add(3);
		hs2.add(4);
		hs2.add(5);
		hs2.add(6);
	
		hs.addAll(hs2);//unin
//		hs.retainAll(hs2);//intersection
//		hs.removeAll(hs2);//present in hs not in hs2
		
		
		if(hs.contains(hs2))
		{
			System.out.println("h2 is subset of hs");
		}
		else if(hs2.contains(hs))
		{
			System.out.println("hs is subset of hs2");
		}
		else
		{
			System.out.println("Not subset");
		}
		System.out.println(hs);
	}

}
