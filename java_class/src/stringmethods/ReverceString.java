package stringmethods;

import java.util.*;

public class ReverceString {

	public static void main(String[]args)
	{
		String s1="Hello everyone how are you";
		String[] a=s1.split(" ");
		for(int i=0;i<a.length;i++)
		{
			a[i]=reva(a[i]);
		}
		String result="";
		for(String e:a)
		{
			result=result+e+" ";
		}
		System.out.println("Given String is: "+s1);
		System.out.println("Result tring is: "+result);
	}
	
	public static String reva(String s)
	{
		String rev=" ";
		for(int i=s.length()-1;i>=0;i--)
		{
			rev=rev+s.charAt(i);
		}
		
		return rev;
	}
}


