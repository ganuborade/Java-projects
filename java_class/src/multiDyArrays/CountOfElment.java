  package multiDyArrays;

import java.util.Scanner;

public class CountOfElment {

	public static void main(String[]args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of matrix:");
		int size = sc.nextInt();
		int a[][]=new int[size][size];
		System.out.println("Enetr the matrix element :");
		for(int i=0;i<a.length;i++)
		{
			for(int j=0;j<a[i].length;j++)
			{
				a[i][j]=sc.nextInt();
			}
		}
		countOfEvenOdd(a);
		
		sc.close();
		
	}
	
	public static void countOfEvenOdd(int a[][])
	{
		int oddCount=0;
		int evenCount=0;
		for(int i=0;i<a.length;i++)
		{
			
			for(int j=0;j<a[i].length;j++)
			{
				if(a[i][j]%2==0)
				{
					evenCount++;
				}
				else
				{
					oddCount++;
				}
				
			}
			
		}
		System.out.println("Even elements count: "+evenCount);
		System.out.println("Odd elements count : "+oddCount);
		
	}
}
