package arrayMethodProgramms;
import java.util.*;
public class ArrayMethodEx4 {
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter aaray size:");
		int size=sc.nextInt();
		int a[]=new int[size];
		for(int i=0;i<a.length;i++)
		{
			a[i]=sc.nextInt();
		}
		int n=sc.nextInt();
		
		System.out.println("Result is: "+(nthlargestElemnt(a,n)));
		sc.close();
	}
	
	
	public static int nthlargestElemnt(int a[],int n)
	{
		int result=0;
		for(int i=0;i<a.length;i++)
		{
			int count =0;
			for(int j=0;j<a.length;j++)
			{
				if(a[j]>a[i])
				{
					count++;
				}
			}
			if(count==(n-1))
			{
				result=a[i];
			}
		}
		return result;
	}
}
