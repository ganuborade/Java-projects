package com.que;

import java.util.PriorityQueue;

public class removeKthSmaa {

	public static void main(String[] args) 
	{
		PriorityQueue<Integer> ad=new PriorityQueue<Integer>();
		ad.offer(12);
		ad.offer(5);
		ad.offer(23);
		ad.offer(35);
		ad.offer(89);
		
		System.out.println(ad);
		
		int k=3;
		for(int i=0;i<k;i++)
		{
			System.out.println(ad.poll());
		}
		System.out.println(ad);
	}
}
