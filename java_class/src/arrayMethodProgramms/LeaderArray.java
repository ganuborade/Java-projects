package arrayMethodProgramms;

import java.util.*;

public class LeaderArray {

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
	
		leaderInArray(a);
		
		
		
		sc.close();
		
	}
	public static void leaderInArray(int a[])
	{
		
		for(int i=0;i<a.length;i++)
		{
			boolean isLeader=true;
			for(int j=i+1;j<a.length;j++)
			{
				
				if(a[i]<=a[j])
				{
					isLeader=false;
					break;
				}
			}
			if(isLeader)
			{
				System.out.print(a[i]+" ");
			}
			
		}
		
		
	}
}
