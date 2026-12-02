package arrayMethodProgramms;

import java.util.Scanner;

public class SubArrayTargetSum {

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
	
		System.out.println("Enter target: ");
		int target=sc.nextInt();
		subArraySum(a,target);
		sc.close();
		
	}
	public static void subArraySum(int a[],int target)
	{
		
		for(int i=0;i<a.length;i++)
		{	
			int sum=0;
			for(int j=i;j<a.length;j++)
			{
				sum=sum+a[j];
				if(sum==target)
				{
					System.out.println("("+i+","+j+" )");
				}
			}
		}
	
	}
}
