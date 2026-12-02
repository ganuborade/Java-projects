package arrayPrograms;
import java.util.Arrays;
import java.util.Scanner;
public class DemoArrray {
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the array size: ");
		int size=sc.nextInt();
		int arr[]=new int[size];
		System.out.println("Enter the array elements one by one: ");
		for(int i=0;i<=arr.length-1;i++)
		{
			arr[i]=sc.nextInt();
		}
		System.out.println("Given array is: "+Arrays.toString(arr));
		sc.close();
	}
}
