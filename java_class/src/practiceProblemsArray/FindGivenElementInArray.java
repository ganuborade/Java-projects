package practiceProblemsArray;
import java.util.Scanner;
public class FindGivenElementInArray {

	public static int findElemet(int num[],int element)
	{
		for(int i=0;i<num.length;i++)
		{
			if(num[i]==element)
			{
				return i;
			}
		}
		return -1;
	}
	
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of array:");
		int size=sc.nextInt();
		int num[]=new int[size];
		System.out.println("Enter array elements:");
		for(int i=0;i<num.length;i++)
		{
			num[i]=sc.nextInt();
		}
		System.out.println("Enter element to find index number:");
		int element=sc.nextInt();
		int index=findElemet(num,element);
		if(index==-1)
		{
			System.out.println("Element not foung in given array!");
		}
		else
		{
			System.out.println("The given element at index: "+index);
		}
		sc.close();
		
	}
}
