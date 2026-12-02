package upcasting;
import java.util.*;
public class Demoex {
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of arrya");
		int size=sc.nextInt();
		int a[]=new int[size];
		System.out.println("Enter elenets one by one");
		for(int i=0;i<a.length;i++)
		{
			a[i]=sc.nextInt();
		}
		System.out.println("Enter the val");
		int key=sc.nextInt();
		System.out.println(replace(a,key));
	}
	public static int replace(int a[],int val)
	{
		int count=0;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]!=val)
			{
				count++;
			}
		}
		return count;
	}
}
