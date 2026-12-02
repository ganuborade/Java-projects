package methodAssingnment;

public class Assign18
{

	public static int factorial()
	{
		int f=1;
		int n=5;
		for(int i=1;i<=n;i++)
		{
			
			f=f*i;
		
		}
		return f;
	}

	public static void main(String[]args)
	{
		System.out.println(factorial());
	}
	
}
