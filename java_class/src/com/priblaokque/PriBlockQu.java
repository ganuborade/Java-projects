package com.priblaokque;

import java.util.concurrent.PriorityBlockingQueue;

public class PriBlockQu 
{
	static PriorityBlockingQueue<Integer> queue=new PriorityBlockingQueue<Integer>();//consumer is implicitly wait to add elemet then consume
//	static PriorityQueue<Integer> queue=new PriorityQueue<Integer>();//null is consumed not wait to add element
	public static void main(String[] args) throws InterruptedException 
	{
		Thread produser=new Thread(()->
		{
			for(int i=1;i<=5;i++)
			{
				System.out.println(i+" is added");
				queue.put(i);
				try {
					Thread.sleep(100);
				} catch (InterruptedException e) {
					
					e.printStackTrace();
				}
			}
		});
		
		produser.start();
		Thread.sleep(100);
		Thread consumer=new Thread(()->
		{
			for(int i=1;i<=6;i++)
			{
				
				try {
					System.out.println(queue.take()+" is consumed");
				} catch (InterruptedException e) {
					
					e.printStackTrace();
				}
			}
		});
		consumer.start();
	}

}
