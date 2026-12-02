package cursers;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.ListIterator;

public class EvenOddConverter //ListIterator
{
	public static void main(String[] args)
	{
		LinkedList<Integer> list=new LinkedList<>(Arrays.asList(10,7,24,15,42,9,6,31));
		
		ListIterator<Integer> lt=list.listIterator();
		while(lt.hasNext())
		{
			Integer i=lt.next();
			if(i%2==0)
			{
				lt.set(i/2);
			}
			else
			{
				lt.set(i*2);
			}
		}
		System.out.println(list);
		
	}
}
