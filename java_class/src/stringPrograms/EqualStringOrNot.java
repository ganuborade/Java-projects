package stringPrograms;

public class EqualStringOrNot {

	public static void main(String[]args)
	{
		String s="Hello";
		String s2="hello";//ignore caes
		if(s.equalsIgnoreCase(s2))
		{
			System.out.println("Equal");
		}
		else
		{
			System.out.println("Not Equal");
		}
	}
}
