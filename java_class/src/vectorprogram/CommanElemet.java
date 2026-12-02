package vectorprogram;

import java.util.Vector;

public class CommanElemet
{
	public static void main(String[] args)
	{
		Vector<String> v1=new Vector<>();
		Vector<String> v2=new Vector<>();
		
		v1.add("apple");
		v1.add("banana");
		v1.add("cherry");
		v1.add("apple");
		
		v2.add("banana");
		v2.add("date");
		v2.add("apple");
		v2.add("aldreberry");
		
		Vector<String> v3=new Vector<>();
		for(String s:v1)
		{
			if(!(v3.contains(s)))
			{
				v3.add(s);
			}
		}
		v3.retainAll(v2);
		System.out.println(v3);
	}
}
