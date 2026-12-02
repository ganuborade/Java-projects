package linkedListEx;
import java.util.LinkedList;
import java.util.Arrays;
public class Qs2 
{
	public static void main(String[] args) 
	{
		LinkedList<Integer> l1=new LinkedList<>(
		Arrays.asList(1,3,5,7,9,11));
		Integer target=2;
		for(int i=0;i<l1.size();i++)
		{
			if(l1.get(i).equals(target))
			{
				l1.remove(i);
			}
		}
		System.out.println(l1);
		
	}
}
