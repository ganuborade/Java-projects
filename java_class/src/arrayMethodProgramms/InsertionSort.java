package arrayMethodProgramms;

import java.util.*;

public class InsertionSort {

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
	
		System.out.println(Arrays.toString(insertionSort(a)));
		
		
		sc.close();
		
	}
	
	public static int[] insertionSort(int a[])
	{
		for(int i=0;i<a.length;i++)
		{
			int key=a[i];
			int j=i-1;
			while(j>=0 && a[j]>key)
			{
				a[j+1]=a[j];
				j--;
			}
			a[j+1]=a[j];
		}
		return a;
	}
}
