  
 package multiDyArrays;

 import java.util.Scanner;

 public class IdentityMatrix {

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
 		System.out.println(" identical :"+checkIdentity(a));
 		
 		sc.close();
 		
 	}
 	public static boolean checkIdentity(int a[][])
 	{
 		boolean isIdentitical=true;
 		outer:
 		for(int i=0;i<a.length;i++)
 		{
 		
 			for(int j=0;j<a[i].length;j++)
 			{
 				if((i==j&&a[i][j]!=1) || (i!=j&&a[i][j]!=0))
 				{
 					isIdentitical=false;
 					break outer;
 				}
 			}
 			
 		}
 		return isIdentitical;
 		
 		
 	}
 }
