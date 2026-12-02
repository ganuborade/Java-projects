  
 package stringPrograms;

 public class RemoveDigitFromString {

 	public static void main(String[]args)
 	{
 		String s="Dhoni07Kohli18Rohit45";
 		String s2="";
 	
 		for(int i=0;i<s.length();i++)
 		{
 			char ch=s.charAt(i);
 			if(!Character.isDigit(ch))
 			{
 				s2=s2+ch;
 			}
 		}
 		System.out.println(s2);
 	}
 }
