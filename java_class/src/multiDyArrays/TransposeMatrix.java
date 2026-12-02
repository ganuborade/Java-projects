package multiDyArrays;

import java.util.Scanner;

public class TransposeMatrix {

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
		matrixSwapping(a);
		
		sc.close();
		
	}
	public static void matrixSwapping(int a[][])
	{
		
		for(int i=0;i<a.length;i++)
		{
	
			for(int j=0;j<a[i].length;j++)
			{
				if(i<j)
				{
					int temp=a[i][j];
					a[i][j]=a[j][i];
					a[j][i]=temp;
				}
			}
			
		}
		
		for(int i=0;i<a.length;i++)
		{
	
			for(int j=0;j<a[i].length;j++)
			{
				System.out.print(" "+a[i][j]+" ");
			}
			System.out.println();
		}
		
	}
}
