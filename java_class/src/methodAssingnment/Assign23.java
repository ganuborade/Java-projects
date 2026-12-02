package methodAssingnment;

public class Assign23
{

	public static boolean checkPalindrom()
	{
		int n=122;
		int rev=0;
		boolean isPalindrom =false;
		int temp=n;
		while(temp!=0)
		{
			int ld=temp%10;
			rev=rev*10+ld;
			temp=temp/10;
		}
		if(n==rev)
		{
			isPalindrom=true;
		}
		return isPalindrom;
	}

	public static void main(String[]args)
	{
		System.out.println(checkPalindrom());
	}
	
}
