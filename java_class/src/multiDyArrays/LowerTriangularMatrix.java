package multiDyArrays;

import java.util.Scanner;

public class LowerTriangularMatrix {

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
		lowerTrimgle(a);
		
		sc.close();
		
	}
	
	public static void lowerTrimgle(int a[][])
	{
		
		for(int i=0;i<a.length;i++)
		{
			
			for(int j=0;j<a[i].length;j++)
			{
				if(i<j)
				{
					System.out.print(" 0 ");
				}
				else
				{
					System.out.print(" "+a[i][j]+" ");
				}
				
			}
			System.out.println();
		}
		
	}
}
