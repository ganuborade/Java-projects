package multiDyArrays;
import java.util.*;
public class MatrixProgram {

	public static void main(String[]args)
	{
		
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number of matrix rows :");
		int r = sc.nextInt();
		System.out.println("Enter the number of matrix columns: ");
		int c=sc.nextInt();
		int a[][]=new int[r][c];
		System.out.println("Enetr the matrix element as per "+r+" rows and "+c+" columns: ");
		for(int i=0;i<r;i++)
		{
			for(int j=0;j<c;j++)
			{
				a[i][j]=sc.nextInt();
			}
		}
		
		System.out.println("Given "+r+" by "+c+" matrix is: ");
		for(int i=0;i<r;i++)
		{
			for(int j=0;j<c;j++)
			{
				System.out.print(" "+a[i][j]+" ");
			}
			System.out.println();
		}
		sc.close();
		
	}
}
