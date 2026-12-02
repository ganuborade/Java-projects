package arrayMethodProgramms;
import java.util.Scanner;
public class FindElemetInArray {
	
	public static int findElementInArray(int a[],int target)
	{
		int index=-1;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]==target)
			{
				index=i;	
			}
		}
		
		return index;
		
	}
	
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of aaray:");
		int size=sc.nextInt();
		int a[]=new int[size];
		System.out.println("Enter the array elements one by one:");
		for(int i=0;i<a.length;i++)
		{
			a[i]=sc.nextInt();
		}
		
		System.out.println("Enter the target element to count apperance in aaray:");
		int target=sc.nextInt();
		System.out.println( "Count of element "+target+"is: "+findElementInArray(a,target));
		
		sc.close();
	}

}
