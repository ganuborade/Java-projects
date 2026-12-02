package arrayPrograms;
import java.util.Scanner;
public class ProductOfOddElements {
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the array size:");
		int size=sc.nextInt();
		int arr[]=new int[size];
		System.out.println("Enter array elements one by one:");
		for(int i=0;i<=arr.length-1;i++)
		{
			arr[i]=sc.nextInt();
		}
		int prod=1;
		for(int e:arr)
		{
			if(e%2==1)
			{
				prod=prod*e;
			}
		}
		System.out.println(prod);
		
		sc.close();
	}

}
