package practiceProblemsArray;
import java.util.Scanner;
import java.util.Arrays;
public class ProductOfElement {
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
		
		prodOfElement(a);
	}
	public static void prodOfElement(int a[])
	{
		int prod=1;
		for(int i:a)
		{
			prod*=i;
		}
		System.out.println("Product is: "+prod);
	}
}
  