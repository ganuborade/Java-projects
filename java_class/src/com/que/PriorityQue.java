package com.que;

import java.util.Arrays;
import java.util.PriorityQueue;

public class PriorityQue 
{
	public static void main(String[] args) 
	{
		PriorityQueue<Integer> ad=new PriorityQueue<Integer>(Arrays.asList(15,9,12,5,20,3,7));
		
		System.out.println(ad);
		
		while(!ad.isEmpty())
		{
			System.out.print(ad.remove()+" ");
		}
			
	}

}
