package methodAssingnment;

public class Assign13 {

	public static void reverceNumber(int n)
	{
		
		int rev=0;
		while(n!=0)
		{
			int ld=n%10;
			rev=rev*10+ld;
			n=n/10;
		}
		System.out.println(rev);
		
		
		
		
	}
	
	public static void main(String[]args)
	{
		
		reverceNumber(345);
	}
}

