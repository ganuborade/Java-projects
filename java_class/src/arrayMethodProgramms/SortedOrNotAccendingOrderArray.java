package arrayMethodProgramms;

import java.util.Scanner;

public class SortedOrNotAccendingOrderArray {

	public static boolean soretdOrNot(int[]a)
	{
		boolean isSorted=true;
		for(int i=0;i<=a.length-2;i++)
		{
				if(a[i+1]<a[i])
				{
					isSorted=false;
					break;
				}
		}
		return isSorted;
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
		
		System.out.println(soretdOrNot(a));
		
		sc.close();
	}
}
