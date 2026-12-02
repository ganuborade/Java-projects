package practiceProblemsArray;

import java.util.Scanner;

public class ProduOdOddElement {

	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of array:");
		int size=sc.nextInt();
		int a[]=new int[size];
		System.out.println("Enter the elemtns one by one:");
		for(int i=0;i<a.length;i++)
		{
			a[i]=sc.nextInt();
		}
		
		SumOfEvenElement(a);
	}
	
	public static void SumOfEvenElement(int a[])
	{
		int prod=1;
		for(int i:a)
		{
			if(i%2==1)
			{
				prod*=i;
			}
		}
		System.out.println("Product of odd is: "+prod);
	}
}
 