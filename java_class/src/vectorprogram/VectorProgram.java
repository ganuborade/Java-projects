package vectorprogram;

import java.util.Vector;

public class VectorProgram 
{
	public static void main(String[] args) 
	{
		Vector<Integer> v1=new Vector<>();
		Vector<Integer> v2=new Vector<>();
		
		v1.add(1);
		v1.add(2);
		v1.add(3);
		v1.add(2);
		
		v2.add(3);
		v2.add(4);
		v2.add(2);
		v2.add(5);
		
		Vector<Integer>v3=new Vector<>();
		
		for(Integer i:v1)
		{
			if(!(v3.contains(i)))
			{
				v3.add(i);
			}
		}
		//System.out.println(v3);
		for(Integer i:v2)
		{
			if(!(v3.contains(i)))
			{
				v3.add(i);
			}
		}
		System.out.println(v3);
	}

	
}
