package stringPrograms;

public class StringReverce {

	public static void main(String[]args)
	{
		String s1="MOTOR";
		String reverce="";
		for(int i=s1.length()-1;i>=0;i--)
		{
			reverce+=s1.charAt(i);
		}
		System.out.println(reverce);
	}
}
