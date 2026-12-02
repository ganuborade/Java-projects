package arrayMethodProgramms;

import java.util.Arrays;
import java.util.Scanner;

public class PrintArrayWithNoDuplicateNumbers {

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
		
		System.out.println(Arrays.toString(printWithNoDuplication(a)));
		sc.close();
	}
	
	public static int[] printWithNoDuplication(int a[])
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
}
