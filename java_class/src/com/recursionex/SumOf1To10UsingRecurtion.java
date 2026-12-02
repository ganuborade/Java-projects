package com.recursionex;

public class SumOf1To10UsingRecurtion 
{
	public static void main(String[] args) 
	{
		System.out.println("sum of 1 to 10 numbers: "+sum(5));
		
		System.out.println("Factorial of 1 to 10 numbers: "+factorial(5));
		
	}
	
	public static int sum(int i) 
	{
		//stop condition
		if(i==1)
		{
			return 1;
		}
		//then how to reverce return
		return i+sum(i-1);
	}
	
	public static int factorial(int i) 
	{
		if(i==1)
		{
			return 1;
		}
		return i*factorial(i-1);
	}

}
