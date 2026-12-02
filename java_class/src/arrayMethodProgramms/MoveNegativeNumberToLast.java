package arrayMethodProgramms;
import java.util.*;
public class MoveNegativeNumberToLast 
{
	public static int[] moveToLast(int a[])
	{
		int b[]=new int[a.length];
		int index=0;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]>=0)
			{
				b[index]=a[i];
				index++;
			}	
		}
		for(int i=0;i<a.length;i++)
		{
			if(a[i]<0)
			{
				b[index]=a[i];
				index++;
			}	
		}
		return b;
	}

	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of an array:");
		int size=sc.nextInt();
		int a[]=new int[size];
		System.out.println("Enter the array elements in accending order:");
		for(int i=0;i<a.length;i++)
		{
			a[i]=sc.nextInt();
		}
		
		System.out.println(Arrays.toString(moveToLast(a)));
		sc.close();
	}
}
