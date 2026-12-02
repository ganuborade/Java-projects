package practiceProblemsArray;

import java.util.Scanner;

public class addAtFirst {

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
		System.out.println("Enter target element: ");
		int target=sc.nextInt();
		
		int result[]=addElementAtFirst(a,target);
		System.out.print("Final Array is: ");
		for(int i=0;i<result.length;i++)
		{
			System.out.print(result[i]+" ");
		}
		System.out.println();
		
		sc.close();
		
	}
	
	public static int [] addElementAtFirst(int a[],int element)
	{
		int b[]=new int[a.length+1];
		b[0]=element;
		for(int i=0;i<a.length;i++)
		{
			b[i+1]=a[i];
		}
		
		return b;
	}
}
