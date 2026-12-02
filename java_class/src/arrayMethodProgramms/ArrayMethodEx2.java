package arrayMethodProgramms;
import java.util.Arrays;
import java.util.Scanner;
public class ArrayMethodEx2 {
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
		System.out.println("Enter elements to add at given index:");
		int element=sc.nextInt();
		System.out.println("Enter Index to add at new element:");
		int index=sc.nextInt();
		System.out.println("Result array: "+Arrays.toString(addelementAtGivenIndex(a,element,index)));
		
		sc.close();
	}
	
	public static int[] addelementAtGivenIndex(int a[],int element,int index)
	{
		int b[]=new int[a.length+1];
		for(int i=0;i<b.length;i++)
		{
			if(i<index)
			{
				b[i]=a[i];
			}
			else if(i==index)
			{
				b[i]=element;
			}
			else
			{
				b[i]=a[i-1];
			}
			
		}
		
		
		return b;
	}
}
  


  


