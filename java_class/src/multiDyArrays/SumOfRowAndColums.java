package multiDyArrays;

import java.util.Scanner;

public class SumOfRowAndColums {

	public static void main(String[]args)
	{
		
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of matrix:");
		int size = sc.nextInt();
		int a[][]=new int[size][size];
		System.out.println("Enetr the matrix element "+size+" by "+size+ ":");
		for(int i=0;i<a.length;i++)
		{
			for(int j=0;j<a[i].length;j++)
			{
				a[i][j]=sc.nextInt();
			}
		}
		sumOfeachRowCol(a);
		
		sc.close();
		
	}
	
	public static void sumOfeachRowCol(int a[][])
	{
		
		for(int i=0;i<a.length;i++)
		{
			int sum=0;
			for(int j=0;j<a[i].length;j++)
			{
				sum+=a[i][j];
			}
			System.out.println("Sum of "+(i+1)+" row: "+sum);
		}
		
		
		
		for(int i=0;i<a.length;i++)
		{
			int sum=0;
			for(int j=0;j<a[i].length;j++)
			{
				sum+=a[j][i];
			}
			System.out.println("Sum of "+(i+1)+" col: "+sum);
		}
	}
}
