package practiceProblemsArray;
import java.util.*;
public class SumOfEvenIndexElement {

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
		
		indexSum(a);
		sc.close();
		
	}
	
	public static void indexSum(int a[])
	{
		int sum=0;
		int prod=1;
		for(int i=0;i<a.length;i++)
		{
			if(i%2==0)
			{
				sum+=a[i];
			}
			else if(i%2==1)
			{
				prod*=a[i];
			}
		}
		System.out.println("the sum of even indexex is: "+sum);
		System.out.println("the prod of odd indexes is: "+prod);
	}
}
