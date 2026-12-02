package methodAssingnment;

public class Assign16
{

	public static void fibonacci(int n)
	{
		int start=0;
		int end=1;
		int sum;
		for(int i=1;i<=n;i++)
		{
			System.out.println(start);
			sum=start+end;
			start=end;
			end=sum;
		}
	}

	public static void main(String[]args)
	{
		fibonacci(10);
	}
	
}
