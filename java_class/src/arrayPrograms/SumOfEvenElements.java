package arrayPrograms;
import java.util.Scanner;
public class SumOfEvenElements {
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter aarat size:");
		int size=sc.nextInt();
		int arr[]=new int[size];
		System.out.println("Enter array elements one by one:");
		for(int i=0;i<=arr.length-1;i++)
		{
			arr[i]=sc.nextInt();
		}
		int sum=0;
		for(int j:arr)
		{
			if(j%2==0)
			{
				sum=sum+j;
			}
		}
		System.out.println(sum);
		
		sc.close();
	}

}
