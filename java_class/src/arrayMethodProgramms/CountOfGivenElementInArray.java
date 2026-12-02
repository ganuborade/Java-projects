package arrayMethodProgramms;

import java.util.Scanner;

public class CountOfGivenElementInArray {
	
	public static int countOfApperanceOfElementInarray(int a[],int target)
	{
		int count=0;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]==target)
			{
				count++;	
			}
		}
		if(count==0)
		{
			return -1;
		}
		return count;
		
	}
	
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of aaray:");
		int size=sc.nextInt();
		int a[]=new int[size];
		System.out.println("Enter the array elements one by one:");
		for(int i=0;i<a.length;i++)
		{
			a[i]=sc.nextInt();
		}
		System.out.println("Enter the target element to count apperance in aaray:");
		int target=sc.nextInt();
		System.out.println( "Count of element "+target+"is: "+countOfApperanceOfElementInarray(a,target));
		
		sc.close();
	}

}
