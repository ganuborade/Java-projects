package arrayPrograms;
import java.util.Scanner;
public class SumOfElements {
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the array size:");
		int size=sc.nextInt();
		int arr[]=new int[size];
		System.out.println("Enter aaray elements one by one: ");
		for(int i=0;i<=arr.length-1;i++)
		{
			arr[i]=sc.nextInt();
		}
		int sum=0;
		for(int e: arr)
		{
			sum=sum+e;
		}
		System.out.println(sum);
		
		sc.close();
	}
}
