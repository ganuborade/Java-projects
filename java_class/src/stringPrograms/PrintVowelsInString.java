
package stringPrograms;
import java.util.Scanner;
public class PrintVowelsInString {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a string: ");
		String s=sc.nextLine();
		for(int i=0;i<s.length();i++)
		{
			char ch=s.charAt(i);
			switch(ch)
			{
				case 'A','E','I','O','U','a','e','i','o','u' ->
				{
					
					System.out.println(s.charAt(i));
				}
			}
		}
		
		sc.close();
	}
}
