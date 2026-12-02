package cursers;

import java.util.Arrays;
import java.util.List;
import java.util.Spliterator;

public class SplitraterDemo2 
{
	public static void main(String[] args) 
	{
		
		List<String> list=Arrays.asList("java","python","c","go");
		
		
		Spliterator<String> sp1=list.spliterator();
		Spliterator<String> sp2=sp1.trySplit();
		sp2.forEachRemaining(t->System.out.println(t));
		sp1.forEachRemaining(t->System.out.println(t));
		
	}

}
