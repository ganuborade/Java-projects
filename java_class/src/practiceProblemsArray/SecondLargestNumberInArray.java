package practiceProblemsArray;
 import java.util.*;
public class SecondLargestNumberInArray {

	public static void secondLargestNumber(int a[])
	{
		int first=Integer.MIN_VALUE;
		int second=Integer.MIN_VALUE;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]>first)
			{
				second=first;
				first=a[i];
			}
			else if(a[i]>second&&a[i]!=first)
			{
				second=a[i];
			}

		}
		System.out.println("Largest number is: "+first);
		System.out.println("Second Largest number is: "+second);
	}
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter array size:");
		int size=sc.nextInt();
		int a[]=new int[size];
		System.out.println("Enter elemet in array:");
		for(int i=0;i<a.length;i++)
		{
			a[i]=sc.nextInt();
		}
		secondLargestNumber(a);
		sc.close();
	}
}
