package stringPrograms;

public class UpperToLowerAndLowerToUpper {

	public static void main(String[]args)
	{
		String s="RoToR";
		String s2="";
		for(int i=0;i<s.length();i++)
		{
			char ch=s.charAt(i);
			if(ch>='A'&&ch<='Z')
			{
				ch=(char)(ch+32);
			}
			else if(ch>='a'&&ch<='z')
			{
				ch=(char)(ch-32);
			}
			s2+=ch;
		}
		System.out.println(s2);
	}
}
