package arrayMethodProgramms;

import java.util.Scanner;

public class MiniDifPairsProgram {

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
	
		System.out.println("The minimum diffrence is: "+minimumDif(a));
		
		
		
		sc.close();
		
	}
	public static int minimumDif(int a[])
	{
		int min=a[0];
		for(int i=0;i<a.length;i++)
		{
			
			for(int j=i+1;j<a.length;j++)
			{
				int diff=Math.abs(a[i]-a[j]);
				if(diff<min)
				{
					min=diff;
				}
				
			}
		}
		return min;
	}
}
