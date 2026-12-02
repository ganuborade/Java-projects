package com.stack;


import java.util.Stack;

public class ReverceStringUsingStack 
{
	public static void main(String[] args)
	{
		StringBuilder s=new StringBuilder("Hello");
		
		Stack<Character> stack=new Stack<Character>();
		
		for(int i=0;i<s.length();i++)
		{
			Character c=s.charAt(i);
			stack.push(c);
		}
		
		StringBuilder reverse=new StringBuilder();
		int size=stack.size();
		
		for(int i=0;i<size;i++)
		{
			reverse.append(stack.pop());
		}
		
		System.out.println("Reverced String : "+reverse);
	}
}
