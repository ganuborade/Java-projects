package practiceProblemsArray;
import java.util.Scanner;
import java.util.Arrays;
public class SampleArray {
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of array:");
		int size=sc.nextInt();
		int a[]=new int[size];
		System.out.println("Enter the elemtns one by one:");
		for(int i=0;i<a.length;i++)
		{
			a[i]=sc.nextInt();
		}
		
		sumOfElement(a);
	}
	public static void sumOfElement(int a[])
	{
		int sum=0;
		for(int i:a)
		{
			sum+=i;
		}
		System.out.println("Sum is: "+sum);
	}
}
