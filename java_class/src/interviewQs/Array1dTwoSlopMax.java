package interviewQs;

import java.util.Scanner;

public class Array1dTwoSlopMax 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of array");
		int n=sc.nextInt();
		int a[]=new int[n];
		for(int i=0;i<a.length;i++)
		{
			a[i]=sc.nextInt();
		}
		
		int max=0;
		int index=0;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]>max)
			{
				max=a[i];
				index=i;
			}	
		}
		
		int s=0;
		for(int i=0;i<index;i++)
		{
			if(a[i]>s)
			{
				s=a[i];
			}	
		}
		
		int s1=0;
		for(int i=index+1;i<a.length;i++)
		{
			if(a[i]>s1)
			{
				s1=a[i];
			}	
		}
		
		System.out.println("peek Element : "+max);
		System.out.println("Left half max : "+s);
		System.out.println("right half max : "+s1);
		
	}

}
