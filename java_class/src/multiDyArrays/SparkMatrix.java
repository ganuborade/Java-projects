 
package multiDyArrays;

import java.util.Scanner;

public class SparkMatrix {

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
		
		System.out.println("Spark :"+SparkMatrix(a));
		
		sc.close();
		
	}
	public static boolean SparkMatrix(int a[][])
	{
		boolean isIdentitical=true;
		int count=0;
		for(int i=0;i<a.length;i++)
		{
			
			for(int j=0;j<a[i].length;j++)
			{
				if(a[i][j]==0)
				{
					count++;
				}
			}
			
		}
		if(count>((a.length*a.length)/2))
		{
			return true;
		}
		else 
		{
			return false;
		}
		
		
	}
}
