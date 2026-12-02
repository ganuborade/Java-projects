package com.recursionex;

public class RecursionDemo 
{
	public static void main(String[] args) 
	{
		run(1);
	}
	public static void run(int i)
	{
		System.out.println(i);
		
		if(i<3)
		{
			run(i+1);
		}
		System.out.println(i);
	}

}
