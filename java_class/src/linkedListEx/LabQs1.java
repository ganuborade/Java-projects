package linkedListEx;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.*;

public class LabQs1 
{
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
//		LinkedList<Integer> list=new LinkedList<>(Arrays.asList(sc.nextInt(),sc.nextInt(),sc.nextInt(),sc.nextInt(),sc.nextInt()));
		
//		Collections.reverse(list);
//		Collections.sort(list);
		
		
//		int left=0;
//		int right=list.size()-1;
//		while(left<right)
//		{
//			Integer temp=list.get(right);
//			list.set(right,list.get(left));
//			list.set(left, temp);
//			left++;
//			right--;
//		}
		
		
		
		LinkedList<String> list=new LinkedList<>(Arrays.asList(sc.next(),sc.next(),sc.next(),sc.next()));
		System.out.println(Collections.min(list));
		
		
		
//		if(list.contains(70))
//		{
//			
//			System.out.println("found");
//		}
//		else
//		{
//			System.out.println("not found");
//		}
	}
}
