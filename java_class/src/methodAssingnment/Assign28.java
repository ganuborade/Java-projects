package methodAssingnment;

public class Assign28
{

	public static boolean isPrime(int n)
	{
		int count=0;
		
		boolean f=false;
		for(int i=1;i<=n;i++)
		{
			
			if(n%i==0)
			{
				count++;
			}
		
		}
		if(count==2)
		{
			f=true;
		}
		return f;
	}

	public static void main(String[]args)
	{
		System.out.println(isPrime(7));
	}
	
}
