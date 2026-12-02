package multiDyArrays;
import java.util.*;
public class DiffOfMatrix {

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
		
		
		matrixDiff(a,b);
		sc.close();
	}
	
	
	//print diffrence of two aaray.
	public static void matrixDiff(int a[][],int b[][])
	{
		System.out.println("The final result:");
		for(int i=0;i<a.length;i++)
		{
			for(int j=0;j<a[i].length;j++)
			{
				System.out.print((a[i][j]-b[i][j])+" ");
			}
			System.out.println();
		}
	}
}
