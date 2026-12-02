package abstractionConcept;
import java.util.Scanner;
public class Abstractionex2 {

	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("---");
		int choice=sc.nextInt();
		sc.nextLine();
		String message = sc.nextLine();
		
		MessageService ms= MessageFactory.getService(choice);
		
		new NotificationService().notifyUser(ms,message);
		
		sc.close();
	}
}
interface MessageService
{
	boolean sendMessage(String message);
}
class EmailSercive implements MessageService
{
	public boolean sendMessage(String message)
	{
		System.out.println("Send messahge via email: "+message);
		return true;
	}
}
class SMSService implements MessageService
{
	public boolean sendMessage(String message)
	{
		System.out.println("Send messahge via SMS: "+message);
		return true;
	}
}
class WhatsAppSercive implements MessageService
{
	public boolean sendMessage(String message)
	{
		System.out.println("Send messahge via WhatsApp: "+message);
		return true;
	}
}
class NotificationService
{
	void notifyUser(MessageService service,String message)
	{
		if(service.sendMessage(message))
		{
			System.out.println("Notification sent succesfullly");
		}
		else
		{
			
		System.out.println("Notification Failled");
		}
	}
}
class MessageFactory
{
	static MessageService getService(int choice)
	{
		MessageService object=null;
		if(choice==1)
		{
			return new EmailSercive();
			
		}
		else if(choice==2)
		{
			return new SMSService();
			
		}
		else if(choice==3)
		{
			return new WhatsAppSercive();
			
		}
		else
		{
			System.out.println("Invalid choice");
			System.exit(0);
		}
		return object;
	}
}