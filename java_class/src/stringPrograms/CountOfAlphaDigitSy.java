package stringPrograms;
import java.util.Scanner;
public class CountOfAlphaDigitSy {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a string: ");
		String s=sc.nextLine();
		int alphabets=0;
		int digits=0;
		int symbols=0;
		for(int i=0;i<s.length();i++)
		{
			char ch=s.charAt(i);
//			if(ch>='A'&&ch<='Z' ||ch>='a'&&ch<='z')
			if(Character.isAlphabetic(ch))
			{
				alphabets++;
			}
//			else if(ch>='0'&&ch<='9')
			else if(Character.isDigit(ch))
			{
				digits++;
			}
			else
			{
				symbols++;
			}
			
		}
		System.out.println("Alphabet: "+alphabets);
		System.out.println("Digit: "+digits);
		System.out.println("Sysmbol: "+symbols);
		
		sc.close();
	}
}
  