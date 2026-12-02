package arrayMethodProgramms;

import java.util.Arrays;
import java.util.Scanner;

public class LeftRotateArrayByKPosition {
	
		public static int[] leftRotateArray(int a[],int k)
		{
			for(int x=1;x<=k;x++)
			{
				int temp=a[0];
				for(int i=0;i<a.length-1;i++)
				{
					a[i]=a[i+1];
				}
				a[a.length-1]=temp;
			}
			return a;
		}
	

	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of an array:");
		int size=sc.nextInt();
		int a[]=new int[size];
		System.out.println("Enter the array elements in accending order:");
		for(int i=0;i<a.length;i++)
		{
			a[i]=sc.nextInt();
		}
		System.out.println("Enter k position:");
		int k=sc.nextInt();
		
		System.out.println(Arrays.toString(leftRotateArray(a,k)));
		sc.close();
	}
}
