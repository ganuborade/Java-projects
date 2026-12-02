package arrayPrograms;
import java.util.Arrays;
import java.util.Scanner;
public class AddElementInArray {
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of array:");
		int size=sc.nextInt();
		int a[]=new int[size];
		System.out.println("Enter array elements one by one:");
		for(int i=0;i<a.length;i++)
		{
			a[i]=sc.nextInt();
		}
		System.out.println("Enter elements to add at last:");
		int element=sc.nextInt();
		System.out.println("Result array: "+Arrays.toString(addelementAtLast(a,element)));
		
		sc.close();
	}
	
	public static int[] addelementAtLast(int a[],int element)
	{
		int b[]=new int[a.length+1];
		
		for(int i=0;i<a.length;i++)
		{
			b[i]=a[i];
			
		}
		b[b.length-1]=element;
		
		return b;
	}
}
