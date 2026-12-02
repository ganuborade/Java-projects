package upcasting;
import java.util.Scanner;
public class Notificatonprogram {
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("---");
		int choice=sc.nextInt();
		NotificationManager sm=new NotificationManager();
		switch(choice)
		{
			case 1->
			{
				EmailNotifaction en=new EmailNotifaction();
				sm.proccesNotification(en);
			}
			case 2->
			{
				SMSNotification s=new SMSNotification();
				sm.proccesNotification(s);
			}
			case 3->
			{
				PushNotification p=new PushNotification();
				sm.proccesNotification(p);
			}
			case 4->
			{
				WhatsAppNotification w=new WhatsAppNotification();
				sm.proccesNotification(w);
			}
			default -> System.out.println("Enter Valid Input");
		}
		
		sc.close();
	}

}
class Notification
{
	public void send()
	{
		
	}
}
class EmailNotifaction extends Notification
{
	public void send()
	{
		System.out.println("Email notification sent");
	}
	
	public void attachPDF()
	{
		System.out.println("PDF attached to mail");
	}
	

}
class SMSNotification extends Notification
{
	public void send()
	
	{
		System.out.println("SMS notification sent");
	}
	
	
	public void verifyNumber()
	{
		System.out.println("Mobile notification sent");
	}
}
class PushNotification extends Notification
{
	public void send()
	{
		System.out.println("Push notifiction sent");
	}
	
	public void enabledVibration()
	{
		System.out.println("Vibration enabled");
	}
	
}
class WhatsAppNotification extends Notification
{
	public void send()
	{
		System.out.println("WhatsApp message sent");
	}
	public void showBlueTickDisplay()
	{
		System.out.println("Blue tick displaed");
	}
	
}
class NotificationManager 
{
	public void proccesNotification(Notification n)
	{
		n.send();
		if(n instanceof EmailNotifaction)
		{
			((EmailNotifaction) n).attachPDF();
		}
		else if(n instanceof SMSNotification)
		{
			((SMSNotification) n).verifyNumber();
		}
		else if(n instanceof PushNotification)
		{
			((PushNotification) n).enabledVibration();
		}
		else if(n instanceof WhatsAppNotification)
		{
			((WhatsAppNotification) n).showBlueTickDisplay();
		}
	}
}