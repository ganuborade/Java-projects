package multiDyArrays;
import java.util.*;
public class PracticeArrayEx {

	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of fisrt array: ");
		int size1=sc.nextInt();
		int [][]a=new int[size1][size1];
		System.out.println("Enter array elements:");
		for(int i=0;i<a.length;i++)
		{
			for(int j=0;j<a[i].length;j++)
			{
				a[i][j]=sc.nextInt();
			}
		}
//		
//		System.out.println("Enter size of second array: ");
//		int size2=sc.nextInt();
//		int [][]b=new int[size2][size2];
//		System.out.println("Enter array elements:");
//		for(int i=0;i<b.length;i++)
//		{
//			for(int j=0;j<b[i].length;j++)
//			{
//				b[i][j]=sc.nextInt();
//			}
//		}
//		
//		sum(a,b);
		sum(a);
	}
	
	
	//public static void sum(int [][]a,int [][]b)
	public static void sum(int [][]a)
	{
		int sum1=0;
		int sum2=0;
		for(int i=0;i<a.length;i++)
		{
				sum1+=a[i][i];
				sum2+=a[i][a.length-1-i];

		}
		System.out.println(sum1);
		System.out.println(sum2);
		

		
	}
}
