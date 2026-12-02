package arrayMethodProgramms;

import java.util.Scanner;

public class FirstNotReapetedElement {
	
	public static int firstNonReapeatedElemet(int a[])
	{
		
		int firstNonReapeatedElemet=-1;
		for(int i=0;i<a.length;i++)
		{
			
			int count = 0;
			for(int j=0;j<a.length;j++)
			{
				if(a[i]==a[j])
				{
					count++;
					
				}
			}
			if(count==1)
			{
				firstNonReapeatedElemet=a[i];
				break;
			}
		}
		return firstNonReapeatedElemet;
		
	}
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
		
		
		System.out.println("First Non reapiting element is: "+firstNonReapeatedElemet(a));
		sc.close();
	}
}
