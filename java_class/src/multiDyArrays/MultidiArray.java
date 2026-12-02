 package multiDyArrays;
 import java.util.*;
 public class MultidiArray {

 	public static void main(String[]args)
 	{
 		
 		
 		Scanner sc = new Scanner(System.in);
 		System.out.println("Enter the number of matrix rows :");
 		int r = sc.nextInt();
 		int a[][]=new int[r][];
 		System.out.println("Enter matrix: ");
 		for(int i=0;i<a.length;i++)
 		{
 			System.out.println("Enter how many number of elements in row "+(i+1));
 			int col=sc.nextInt();
 			a[i]=new int[col];
 			//a[i]=new int[sc.nextInt()];
 			System.out.println("Enter elements in row "+(i+1));
 			for(int j=0;j<a[i].length;j++)
 			{
 				a[i][j]=sc.nextInt();
 			}
 		}
 		
 		System.out.println("Given matrix is: ");
 		for(int i=0;i<a.length;i++)
 		{
 			for(int j=0;j<a[i].length;j++)
 			{
 				System.out.print(" "+a[i][j]+" ");
 			}
 			System.out.println();
 		}
 		sc.close();
 		
 	}
 }

