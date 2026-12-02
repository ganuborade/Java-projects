package stringPrograms;

public class PalindromOrNot {

	public static void main(String[]args)
	{
		String s1="MOTOR";
		String reverce="";
		for(int i=s1.length()-1;i>=0;i--)
		{
			reverce+=s1.charAt(i);
		}
		//System.out.println(reverce);
		if(reverce.equals(s1))
		{
			System.out.println("Palindrom");
		}
		else
		{
			System.out.println("Not Palindrom");
		}
	}
}
  