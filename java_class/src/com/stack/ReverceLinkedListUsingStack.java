package com.stack;
import java.util.*;
public class ReverceLinkedListUsingStack 
{
	public static void main(String[] args)
	{
		LinkedList<Integer> ll=new LinkedList<Integer>(Arrays.asList(10,20,30,40));
		Stack<Integer> stack=new Stack<>();
		for(Integer i:ll)
		{
			stack.push(i);
		}
		ll.clear();
		for(int i=0;!stack.isEmpty();i++)
		{
			ll.add(stack.pop());
		}
		
		System.out.println(ll);
	}

}
