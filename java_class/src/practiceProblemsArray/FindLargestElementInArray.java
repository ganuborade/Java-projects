package practiceProblemsArray;
import java.util.*;
public class FindLargestElementInArray {
	public static void getLargest(int num[])
	{
		int largest=Integer.MIN_VALUE;
		int smallest=Integer.MAX_VALUE;
		for(int i=0;i<num.length;i++)
		{
			if(num[i]>largest)
			{
				largest=num[i];
			}
			if(num[i]<smallest)
			{
				smallest=num[i];
			}
		}
		System.out.println("The smallest is: "+largest);
		System.out.println("The smallest is: "+smallest);
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of array:");
		int size=sc.nextInt();
		int num[]=new int[size];
		System.out.println("Enter the element of array:");
		for(int i=0;i<num.length;i++)
		{
			num[i]=sc.nextInt();
		}
		
		
		getLargest(num);
	}
}
