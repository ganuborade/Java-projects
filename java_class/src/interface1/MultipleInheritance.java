package interface1;

public class MultipleInheritance {
	public static void main(String[]args)
	{
		Fan f=new Fan();
		f.turnOn();
		f.turnOff();
		
		Mobile m=new Mobile();
		m.connectToWifi(); 
		
		Speaker s=new Speaker();
		s.turnOn();
		s.connectToWifi();
		s.turnOff();
	}

}
interface Electronics
{
	void turnOn();
	void turnOff();
}
interface SmartDevices
{
	void connectToWifi();
}
class Fan implements Electronics
{
	public void turnOn()
	{
		System.out.println("Fan is turnned on");
	}
	public void turnOff()
	{
		System.out.println("Fan is turnned off");
	}
}

class Mobile implements SmartDevices
{
	public void connectToWifi()
	{
		System.out.println("Mobile is connected to wifi ");
	}
}
class Speaker implements Electronics,SmartDevices
{
	public void turnOn()
	{
		System.out.println("Speaker is turnned on");
	}
	public void turnOff()
	{
		System.out.println("Speaker is turnned off");
	}
	public void connectToWifi()
	{
		System.out.println("Speaker is connected to wifi ");
	}
}