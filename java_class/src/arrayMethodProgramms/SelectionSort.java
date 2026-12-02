package arrayMethodProgramms;

import java.util.Arrays;
import java.util.Scanner;

public class SelectionSort {

	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of array:");
		int size=sc.nextInt();
		int a[]=new int[size];
		System.out.println("Enter the array elements: ");
		for(int i=0;i<a.length;i++)
		{
			a[i]=sc.nextInt();
		}
	
		System.out.println(Arrays.toString(selectionSort(a)));
		
		sc.close();
	}
	
	public static int[] selectionSort(int a[])
	{
		for(int i=0;i<a.length-1;i++)
		{
			int minIndex=i;
			for(int j=i+1;j<a.length-1;j++)
			{
				if(a[j]<a[minIndex])
				{
					minIndex=j;
					
				}
			}
			int temp=a[minIndex];
			a[minIndex]=a[i];
			a[i]=temp;
		}
		return a;
	}
}
