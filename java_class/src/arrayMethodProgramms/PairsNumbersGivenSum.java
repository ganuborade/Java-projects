package arrayMethodProgramms;

import java.util.Arrays;
import java.util.Scanner;

public class PairsNumbersGivenSum {

	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of array:");
		int size=sc.nextInt();
		int a[]=new int[size];
		System.out.println("Enter the array elements: ");
		for(int i=0;i<a.length;i++)
		{
			a[i]=sc.nextInt();
		}
		System.out.println("Enter target sum");
		int target=sc.nextInt();
		a=removeDuplicateNumber(a);
		sumOfPairsByGivenNumber(a,target);
		
		
		sc.close();
		
	}
	
	public static int[] removeDuplicateNumber(int a[])
	{
		int count=0;
		for(int i=0;i<a.length;i++)
		{
			boolean isPresent=false;
			for(int j=0;j<=i-1;j++)
			{
				if(a[j]==a[i])
				{
					isPresent=true;
					break;
				}
				
			}
			if(isPresent==false)
			{
				count++;
			}
		}
		int b[]=new int[count];
		int index=0;
		for(int i=0;i<a.length;i++)
		{
			boolean isPresent=false;
			for(int j=0;j<=i-1;j++)
			{
				if(a[j]==a[i])
				{
					isPresent=true;
					break;
				}
				
			}
			if(isPresent==false)
			{
				b[index]=a[i];
				index++;
			}
		}
		
		return b;
	
	}
	public static void sumOfPairsByGivenNumber(int a[],int target)
	{
		boolean isNotFound=false;
		for(int i=0;i<a.length;i++)
		{
			
			for(int j=i+1;j<a.length;j++)
			{
				if((a[i]+a[j])==target)
				{
					System.out.println("( "+a[i]+" ,"+a[j]+" )");
					isNotFound=true;
				}
			}
			
		}
		if(isNotFound==false)
		{
			System.out.println("Pair Not found");
		}
		
		
		
	}
}
