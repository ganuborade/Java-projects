package com.recursionex;

public class SumOfDigitUsingRecursion 
{
	public static void main(String[] args) 
	{
		
		System.out.println("sum of digits: "+sumOfDigits(3462));
	}
	
	public static int sumOfDigits(int num) 
	{
		//stop condition
		if(num<10)
		{
			return num;
		}
		//then how to reverce return
		return (num%10)+sumOfDigits(num/10);
	}
}
