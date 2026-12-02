package multiDyArrays;
import java.util.Scanner;

public class MultipyMatrix {

	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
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
		
		multiplymartix(a,b);
		sc.close();
	}
	
	public static void multiplymartix(int a[][],int b[][])
	{
		for(int i=0;i<a.length;i++)
		{
			for(int j=0;j<b[i].length;j++)
			{
				int sum=0;
				for(int k=0;k<a.length;k++)
				{
					sum=sum+(a[i][k] * b[k][j] );
				}
				System.out.print(sum+" ");
			}
			System.out.println();			
		}
	
	}
}
