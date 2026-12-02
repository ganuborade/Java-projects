package arrayMethodProgramms;
import java.util.*;
public class ReverceOfArray {
		public static void  main(String[]args)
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
			
		System.out.println("Result array: "+Arrays.toString(nthlargestElemnt2(a)));
			
			sc.close();
		}
		
		

//		public static int[] nthlargestElemnt(int a[])
//		{
//			int b[]=new int[a.length];
//			for(int i=0;i<b.length;i++)
//			{
//				b[i]=a[(a.length-1)-i];
//			}
//			return b;
//		}
		

		public static int[] nthlargestElemnt2(int a[])
		{
			int x=0;
			int y=a.length-1;
			while(x<y)
			{
				int temp=a[x];
				a[x]=a[y];
				a[y]=temp;
				x++;
				y--;
			}
			return a;
		}

}
