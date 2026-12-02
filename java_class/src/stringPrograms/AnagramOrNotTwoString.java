package stringPrograms;

import java.util.Arrays;

public class AnagramOrNotTwoString {

	public static void main(String[]args)
	{
		String s1="RACE";
		String s2="CARE";
		char [] a=new char[s1.length()];
		for(int i=0;i<s1.length();i++)
		{
			a[i]=s1.charAt(i);
		}
		System.out.println(Arrays.toString(a));
		
		if(s1.equals(s2))
		{
			System.out.println("Anagram");
		}
		else
		{
			System.out.println("Not anagram");
		}
	}
}
