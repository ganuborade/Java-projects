package practiceProblemsArray;
 import java.util.*;
public class CountEvenAndOddElement {

	public static void countElementsEvenAndOdd(int a[])
	{
		int even=0; int odd=0;
		for(int i:a)
		{
			if(i%2==0)
			{
				even++;
			}
			else
			{
				odd++;
			}
		}
		System.out.println("Even Element count: "+even+"\nOdd Element count: "+odd);
	}
	
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of array:");
		int size=sc.nextInt();
		int a[]=new int[size];
		System.out.println("Enter the element of array:");
		for(int i=0;i<a.length;i++)
		{
			a[i]=sc.nextInt();
		}
		countElementsEvenAndOdd(a);
		
		sc.close();
	}
}
