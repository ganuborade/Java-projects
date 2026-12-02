package multiDyArrays;

import java.util.Scanner;

public class MatrixEquality {

	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		
		//first array reading from user
		System.out.println("Enter the matrix size1 :");
		int size1 = sc.nextInt();
		int a[][]=new int[size1][size1];
		System.out.println("Enetr first matrix elements: ");
		for(int i=0;i<a.length;i++)
		{
			for(int j=0;j<a[i].length;j++)
			{
				a[i][j]=sc.nextInt();
			}
		}
	
		//second array reading from user
		System.out.println("Enter the matrix size2 :");
		int size2 = sc.nextInt();
		int b[][]=new int[size2][size2];
		System.out.println("Enetr second matrix elements: ");
		for(int i=0;i<b.length;i++)
		{
			for(int j=0;j<b[i].length;j++)
			{
				b[i][j]=sc.nextInt();
			}
		}
		
		System.out.println("The final result: ");
		System.out.print(equalOrNot(a,b));
		sc.close();
	}
	
	public static boolean equalOrNot(int a[][],int b[][])
	{
		
		boolean areEqual=true;
		outer:
		for(int i=0;i<a.length;i++)
		{
			inner:
			for(int j=0;j<a[i].length;j++)
			{
				if(a[i][j]!=b[i][j])
				{
					areEqual=false;
					break outer;
				}
			}
			
		}
		return areEqual;
	}
}
