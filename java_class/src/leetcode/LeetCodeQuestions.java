package leetcode;
import java.util.*;
public class LeetCodeQuestions 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of arrya");
		int size=sc.nextInt();
		int nums[]=new int[size];
		System.out.println("Enter elenets one by one");
		for(int i=0;i<nums.length;i++)
		{
			nums[i]=sc.nextInt();
		}
		System.out.println("Enter the val");
		int val=sc.nextInt();
		//System.out.println("Count of unique element in array are:"+replace(nums,val));
		replace(nums,val);
		
		sc.close();
	}
	public static void replace(int nums[],int val)
	{
		int count=0;
		for(int i=0;i<nums.length;i++)
		{
			if(nums[i]!=val)
			{
				count++;
			}
			else if(nums[i]==val)
			{
				nums[i]=Integer.MAX_VALUE;
			}
		}
		Arrays.sort(nums);
		System.out.println("Count of duplicate val is: "+count);
		System.out.print("Unique element is array are: ");
		int b[]=new int[nums.length-count];
		for(int j=0;j<b.length;j++)
		{
			
			b[j]=nums[j];
		}
		for(int x:b)
		{
			
			System.out.print(x+" ");
		}
		System.out.println();
		
		 
	}
}
