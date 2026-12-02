package linkedListEx;
import java.util.LinkedList;
import java.util.Arrays;
public class Qs1 
{
	public static void main(String[] args) 
	{
		LinkedList<Integer> l1=new LinkedList<>(
		Arrays.asList(1,3,5,7,9,11));
		LinkedList<Integer> l2=new LinkedList<>(Arrays.asList(2,4,6,8));
		
		LinkedList<Integer> result=new LinkedList<>();//Result linkedList
		int x=0;
		int y=0;
		while(x<l1.size()&&y<l2.size())
		{
			if(l1.get(x)<l2.get(y))
			{
				result.add(l1.get(x));
				x++;
			}
			else
			{
				result.add(l2.get(y));
				y++;
			}
		}
		while(x<l1.size())
		{
			result.add(l1.get(x));
			x++;
		}
		while(x<l2.size())
		{
			result.add(l2.get(y));
			y++;
		}
		
		System.out.println(result);
		
	}
}
