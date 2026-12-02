package stringPrograms;

public class ConvrtingToUpperCase {

	public static void main(String[] args) {
		
		String s="Hello everyone good morning how was the your day!";
		String upperCase=s.toUpperCase();
//		String upperCase="";
//		for(int i=0;i<s.length();i++)
//		{
//			char ch=s.charAt(i);
//			if(ch>='a'&&ch<='z')
//			{
//				ch=(char)(ch-32);
//			}
//			upperCase+=ch;
//		}
		System.out.println(upperCase);
	}
}
