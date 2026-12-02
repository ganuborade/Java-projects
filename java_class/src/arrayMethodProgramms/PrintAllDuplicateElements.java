package arrayMethodProgramms;

import java.util.Arrays;
import java.util.Scanner;

public class PrintAllDuplicateElements {

	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of an array:");
		int size=sc.nextInt();
		int a[]=new int[size];
		System.out.println("Enter the array elements in accending order:");
		for(int i=0;i<a.length;i++)
		{
			a[i]=sc.nextInt();
		}
		
		printDuplicateNumbers(a);
		sc.close();
	}
	
	public static void printDuplicateNumbers(int a[])
	{
	
		for(int i=0;i<a.length;i++)
		{
			boolean isPresent=false;
			for(int j=0;j<=i-1;j++)
			{
				if(a[i]==a[j])
				{
					isPresent=true;
					break;
				}
			}
			if(isPresent==false)
			{
				int count=0;
				for(int j=0;j<=i-1;j++)
				{
					count++;
				}
				if(count>1)
				{
					 
				}
			}
		}
		
		
	
	}
}
