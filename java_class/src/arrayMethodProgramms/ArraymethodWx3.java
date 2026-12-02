package arrayMethodProgramms;
import java.util.Arrays;
import java.util.Scanner;
public class ArraymethodWx3 {
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of aaray: ");
		int size=sc.nextInt();
		int a[]=new int[size];
		System.out.println("enter elemets to add in aaray:");
		for(int i=0;i<a.length;i++)
		{
			a[i]=sc.nextInt();
			
		}
		System.out.println("Result Array : "+Arrays.toString(deleteElementInArray(a)));
		sc.close();
	}
	
	public static int []deleteElementInArray(int[]a)
	{
		int b[]=new int[a.length-1];
		for(int i=0;i<b.length;i++)
		{
			b[i]=a[i];
		}
		return b;
	}
}
  


  


