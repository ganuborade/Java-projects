package stringPrograms;
import java.util.Scanner;
public class UpperCaseOnly {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a string: ");
		String s=sc.nextLine();
		for(int i=0;i<s.length();i++)
		{
			char ch=s.charAt(i);
			if(ch>='A'&&ch<='Z')
			{
				System.out.println(s.charAt(i));
			}
			
		}
		
		sc.close();
	}
}
  