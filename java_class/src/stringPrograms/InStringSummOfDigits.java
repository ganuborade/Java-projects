package stringPrograms;

public class InStringSummOfDigits {

	public static void main(String[]args)
	{
		String s="Dhoni07Kohli18Rhit45";
		int sum=0;
		for(int i=0;i<s.length();i++)
		{
			char ch=s.charAt(i);
			if(Character.isDigit(ch))
			//if(!(ch>='A'&&ch<='Z'||ch>='a'&&ch<='z'))
			{
				sum=sum+(ch-48);
			}
		}
		System.out.println(sum);
	}
}
