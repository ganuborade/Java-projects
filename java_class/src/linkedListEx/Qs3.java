package linkedListEx;
import java.util.LinkedList;
import java.util.Arrays;
import java.util.Collections;
public class Qs3
{
	public static void main(String[] args) 
	{
		LinkedList<String> l1=new LinkedList<>(
		Arrays.asList("east","west","north","south"));
//		Collections.reverse(l1);
		int left=0;
		int rigth=l1.size()-1;
		while(left<rigth)
		{
			String temp=l1.get(rigth);
			l1.set(rigth,l1.get(left));
			l1.set(left, temp);
			left++;
			rigth--;
			
		}
		System.out.println(l1);
		
	}
}
