package interviewQs;

import java.util.Scanner;


public class SubArraySum 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter n ");
		int n=sc.nextInt();
		int a[]=new int[n];
		for(int i=0;i<a.length;i++)
		{
			a[i]=sc.nextInt();
		}
		
		int min=Integer.MAX_VALUE;
		int minIndex=0;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]>min)
			{
				min=a[i];
				minIndex=i;
			}
		}
		if(min<0)
		{
			a[minIndex]=~(a[minIndex]);
		}
		int maxsum=0;
		for(int i=0;i<a.length;i++)
		{
			for(int j=i;j<a.length;j++)
			{
				int sum=0;
				
				for(int k=i;k<=j;k++)
				{
					
					sum+=a[k];
				}
				if(sum>maxsum)
				{
					maxsum=sum;
					
				}
			}
		}
		
			System.out.println("Sum is "+maxsum);
			
		
		
	}

}
