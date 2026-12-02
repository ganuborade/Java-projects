package arrayPrograms;

import java.util.Arrays;

public class ArrayObjectClasses {

//	public static void main(String[]args)
//	{
//		int a[]= {10,60,30,50};
//		int b[]= {10,60,30,50};
//		//Arrays.binarySearch(a,30);
//		System.out.println(Arrays.equals(a,b));
//	}
	
//	public static void main(String[]args)
//	{
//		int a[]= {10,60,30,50};
//		
//		Arrays.binarySearch(a,30);
//		System.out.println(Arrays.binarySearch(a, 30));
//	}
	
//	public static void main(String[]args)
//	{
//		int a[]= {10,20,30,50};
//		int b[]= {10,60,30,50};
//		//Arrays.binarySearch(a,30);
//		System.out.println(Arrays.mismatch(a,b));
//	}
	
	
	public static void main(String[]args)
	{
		int a[]= {10,60,30,50,30};
		int b[]= new int[5];
		b=Arrays.copyOf(a,3);
		System.out.println(Arrays.toString(b));
	}
}
