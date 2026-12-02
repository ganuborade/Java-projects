package arrayMethodProgramms;
import java.util.*;
public class SearchElentUsingBinary {
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of an array:");
		int size=sc.nextInt();
		int a[]=new int[size];
		System.out.println("Enter the array elements in accending order:");
		for(int i=0;i<a.length;i++)
		{
			a[i]=sc.nextInt();
		}
		
		System.out.println("Enter element to search:");
		int element=sc.nextInt();
		System.out.println(element+" element is at index: "+searchBinary(a,element));
		sc.close();
	}
	
	public static int searchBinary(int a[],int element)
	{
		int start=0;
		int end=a.length-1;
		while(start<=end)
		{
			int mid=(start+end)/2;
			if(a[mid]==element)
			{
				return mid;
			}
			else if(a[mid]<element)
			{
				start=mid+1;
			}
			else
			{
				end=mid-1;
			}
		}
		return -1;
	}
}
