package arrayMethodProgramms;

import java.util.Scanner;

public class SubArrayProgram 
{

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
		subArray(a);
		
		
		sc.close();
	}

	public static void subArray(int a[])
	{
		int maxSum=a[0];
		for(int i=0;i<a.length;i++)
		{																															
			for(int j=i;j<a.length;j++)
			{
				//System.out.println("[ "+a[i]+" "+a[j]+" ]");
				int sum=0;
				System.out.print("[ ");
				for(int k=i;k<=j;k++)
				{
					sum+=a[k];
					System.out.print(a[k]+" ");
				}
				System.out.println("] = "+sum);
				if(sum>maxSum)
				{
					maxSum=sum;
				}
			}
		}
		System.out.println("\nmax sum: "+maxSum);
	}
}
