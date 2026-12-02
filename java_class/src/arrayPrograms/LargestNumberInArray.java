package arrayPrograms;
import java.util.Scanner;
public class LargestNumberInArray {
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of array:");
		int size=sc.nextInt();
		int a[]=new int[size];
		System.out.println("enter array elements one by one:");
		for(int i=0;i<a.length;i++)
		{
			a[i]=sc.nextInt();
		}
		int max=Integer.MIN_VALUE;
		int max2=Integer.MIN_VALUE;
		for(int i:a)
		{
			if(i>max)
			{
				max2=max;
				max=i;
			}
			else
			{
				max2=i;
			}
		}
		System.out.println("Largest between them is: "+max2);
		sc.close();
	}

}
