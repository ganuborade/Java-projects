package linkedListEx;
import java.util.LinkedList;
import java.util.Arrays;
import java.util.Collections;
public class Qs4
{
	public static void main(String[] args) 
	{
		LinkedList<String> l1=new LinkedList<>(
		Arrays.asList("r","o","t","o","r"));
		LinkedList<String> temp=new LinkedList<String>(l1);
//		Collections.reverse(l1);
		int left=0;
		int rigth=l1.size()-1;
		while(left<rigth)
		{
			String tempn=l1.get(rigth);
			l1.set(rigth,l1.get(left));
			l1.set(left, tempn);
			left++;
			rigth--;
			
		}
		if(l1.equals(temp))
		{
			
			System.out.println("Palindrome");
		}
		else
		{
			System.out.println("Not palindrome");
		}
		
	}
}
