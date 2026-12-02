package userdefineexception;
import java.util.*;
public class UserException {
public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		int age=sc.nextInt();
		System.out.println("Enter age: ");
		try
		{
			if(age<0||age>100)
			{
				throw new InvalidAgeException("Age munt be below 100");
			}
			
			System.out.println("age accepted");
		}
		catch(InvalidAgeException e)
		{
			e.printStackTrace();
		}
	}

}
class InvalidAgeException extends Throwable
{
	public InvalidAgeException(String msg)
	{
		super(msg);
	}
}