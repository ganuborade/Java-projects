package arrayMethodProgramms;

import java.util.Scanner;

public class FirstReapitedElementInArray {
	
	public static int firstReapeatedElemet(int a[])
	{
		
		int firstReapeatedElemet=-1;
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
			if(count>1)
			{
				firstReapeatedElemet=a[i];
				break;
			}
		}
		return firstReapeatedElemet;
		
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
		
		
		System.out.println("First reapiting element is: "+firstReapeatedElemet(a));
		sc.close();
	}
}
