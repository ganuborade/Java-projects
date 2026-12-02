package arrayPrograms;
import java.util.*;
public class PracticeProgram {

	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter array size: ");
		int size=sc.nextInt();
		int a[]=new int[size];
		System.out.println("enter array element one by one:");
		for(int i=0;i<a.length;i++)
		{
			a[i]=sc.nextInt();
		}
		System.out.println("Enter element to search:");
		int number=sc.nextInt();
		System.out.println(number+" is at index: "+searchBinary(a,number));
		sc.close();
	}
	
	public static int searchBinary(int a[],int number) {
		
		for(int i=0;i<a.length;i++)
		{
			if(a[i]==number)
			{
				return i;
			}
		}
		return -1;
	}
}
