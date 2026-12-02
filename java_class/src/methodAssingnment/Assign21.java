package methodAssingnment;

public class Assign21
{

	public static boolean isPrime()
	{
		int count=0;
		int n=7;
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
		System.out.println(isPrime());
	}
	
}
