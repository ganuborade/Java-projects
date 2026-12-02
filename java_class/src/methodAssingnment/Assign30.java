package methodAssingnment;

public class Assign30
{

	public static boolean sumDigits( int n)
	{
		boolean f=false;
		int count=0;
		int temp=n;
		while(temp!=0)
		{
			
			count++;
			temp=temp/10;
		}
		temp=n;
		int sum=0;
		while(temp!=0)
		{
			int prod=1;
			int ld=temp%10;
			for(int i=1;i<=count;i++)
			{
				prod=prod*ld;
			}
			sum=sum+prod;
			temp=temp/10;
			
		}
		if(sum==n)
		{
			f=true;
		}
		return f;
	}

	public static void main(String[]args)
	{
		System.out.println(sumDigits(2));
	}
	
}
