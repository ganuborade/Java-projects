package arrayMethodProgramms;

import java.util.Arrays;
import java.util.Scanner;

public class RightRotateByKPosition {
	
		public static int[] rightRotateArray(int a[],int k)
		{
			for(int x=1;x<=k;x++)
			{
				int temp=a[a.length-1];
				for(int i=a.length-2;i>=0;i--)
				{
					a[i+1]=a[i];
				}
				a[0]=temp;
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
		
		System.out.println(Arrays.toString(rightRotateArray(a,k)));
		sc.close();
	}
}
  