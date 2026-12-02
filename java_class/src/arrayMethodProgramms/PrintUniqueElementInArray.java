package arrayMethodProgramms;

import java.util.*;

public class PrintUniqueElementInArray {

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
		
		
		int result[]=findunuqeEelement(a);
		System.out.print("Count of uique elements is: ");
		for(int i=0;i<result.length;i++)
		{
			System.out.print(result[i]+" ");
		}
		System.out.println();
		sc.close();
	}
	
	public static int[] findunuqeEelement(int a[])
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
					b[i]=a[i];
					index++;
			}
				
		}
		return b;
	}
}
