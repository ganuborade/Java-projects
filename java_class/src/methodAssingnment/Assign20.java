package methodAssingnment;

public class Assign20
{

	public static int reverseNumber()
	{
		int rev=0;
		int n=1234;
		while(n!=0)
		{
			
			int ld=n%10;
			rev=rev*10+ld;
			n=n/10;
		
		}
		return rev;
	}

	public static void main(String[]args)
	{
		System.out.println(reverseNumber());
	}
	
}
