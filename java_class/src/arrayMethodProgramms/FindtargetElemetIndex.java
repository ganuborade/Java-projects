package arrayMethodProgramms;
import java.util.Scanner;

public class FindtargetElemetIndex {

	public static int search(int nums[],int target)
	{
		
		int index=0;
		for(int i=0;i<nums.length;i++)
		{
			if(nums[i]==target)
			{
				index=i;
				break;
			}
			else if(nums[i]>target)
			{
				index=i;
				break;
			}
			
		}
		return index;
	}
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
		System.out.println("Enter target number:");
		int target=sc.nextInt();
		System.out.println("The "+target+" number at index: "+search(a,target));
		sc.close();
	}
}
