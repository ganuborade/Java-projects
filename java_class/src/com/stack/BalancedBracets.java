package com.stack;

import java.util.Stack;
public class BalancedBracets
{
	public static void main(String[] args)
	{
		
		String s="{[()()]}";
		
		Stack<Character> stack=new Stack<Character>();
		
		for(int i=0;i<s.length();i++)
		{
			Character ch=s.charAt(i);
			if(ch=='{'||ch=='['||ch=='(')
			{
				stack.push(ch);
			}
			else
			{
				if(!stack.isEmpty())
				{
					Character popedElement=stack.peek();
					if((ch=='}'&&popedElement=='{')||(ch==']'&&popedElement=='[')||(ch==')'&&popedElement=='('))
					{
						stack.pop();
					}
					
				}
				
			}
		}
		if(stack.isEmpty())
		{
			System.out.println("Balanced string of brackets");
		}
		else
		{
			System.out.println("Unbalanced string of brackets");
		}
		
		
	}

}
