package arrayPrograms;
import java.util.Scanner;
public class SumAndProd 
{
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the aarya size:");
		int size=sc.nextInt();
		int a[]=new int[size];
		System.out.println("enter arry elements one by one:");
		for(int i=0;i<=a.length-1;i++)
		{
			a[i]=sc.nextInt();
		}
		int sum=0;
		int prod=1;
		for(int i=0;i<=a.length-1;i++)
		{
			if(i%2==0)
			{
				sum+=a[i];	
			}
			else
			{
				prod*=a[i];
			}	
		}
		System.out.println(sum);
		System.out.println(prod);
		
		sc.close();
	}
}
