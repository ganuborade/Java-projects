package cursers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;


public class RemoveStringusingIteartor 
{
	public static void main(String[] args)
	{
		ArrayList<String> a=new ArrayList<>(
				Arrays.asList("apple","mango","chery"));
		Iterator<String> itr=a.iterator();
		while(itr.hasNext())
		{
			if(itr.next().length()>3)
			{
				System.out.println(itr.next());
			}
		}
	}

}
