package methodAssingnment;

public class Assign22
{

	public static int sumDigits()
	{
		int n=456;
		int sum=0;
		
		while(n!=0)
		{
			int ld=n%10;
			sum=sum+ld;
			n=n/10;
		}
		
		return sum;
	}

	public static void main(String[]args)
	{
		System.out.println(sumDigits());
	}
	
}
