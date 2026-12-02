package interviewQs;

import java.util.Scanner;

public class ArryCostFindmin 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		int a[]= {1,5,2,8,3};
		int index=0;
		int lowestCost=Integer.MAX_VALUE;
		while(index<a.length-1)
		{
			//first half
			int min=Integer.MAX_VALUE;
			int max=Integer.MIN_VALUE;
			int first=0;
			int last=index;
			for(int i=0;i<index;i++)
			{
				if(a[i]>max)
				{
					max=a[i];
				}
				if(a[i]<min)
				{
					min=a[i];
				}
			}
			int firstHalfCost=(Math.abs(min-max)+Math.abs(first-last));
			//second half
			 min=Integer.MAX_VALUE;
			 max=Integer.MIN_VALUE;
			 first=0;
			 last=index;
			for(int i=index+1;i<a.length;i++)
			{
				if(a[i]>max)
				{
					max=a[i];
				}
				if(a[i]<min)
				{
					min=a[i];
				}
			}
			
			int secondHalfCost=(Math.abs(min-max)+Math.abs(first-last));
			if((firstHalfCost+secondHalfCost)<lowestCost)
			{
				
			}
		}
		
	}

}
