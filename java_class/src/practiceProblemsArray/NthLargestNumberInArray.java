package practiceProblemsArray;

import java.util.Scanner;

public class NthLargestNumberInArray {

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
		System.out.println("Enter value of n: ");
		int n=sc.nextInt();
		System.out.println(n+" th largest number in array is : "+nthLargest(a,n));
		
		
		sc.close();
		
	}
	public static int nthLargest(int a[],int n)
	{
		int result=0;
		for(int i=0;i<a.length;i++)
		{
			int count=0;
			for(int j=0;j<a.length;j++)
			{
				
				if(a[j]>a[i])
				{
					count++;
				}
			}
			if(count==(n-1))
			{
				result=a[i];
				break;
			}
		}
		
		return result;
	}
}
