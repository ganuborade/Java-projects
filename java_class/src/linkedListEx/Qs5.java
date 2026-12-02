package linkedListEx;
import java.util.LinkedList;
import java.util.Arrays;
import java.util.Collections;
public class Qs5
{
	public static void main(String[] args) 
	{
		LinkedList<Integer> l1=new LinkedList<>(
		Arrays.asList(2,3,4,2,3,4,5,6,7));
		
		LinkedList<Integer> result=new LinkedList<Integer>();
		for(int i=0;i<l1.size();i++)
		{
			if(!result.contains(l1.get(i)))
			{
				result.add(l1.get(i));
			}
		}
		System.out.println(l1);
	}
}
