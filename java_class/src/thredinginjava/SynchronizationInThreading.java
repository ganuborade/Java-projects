package thredinginjava;

public class SynchronizationInThreading 
{
	public static void main(String[] args) {
		
		
		Bathroom b=new Bathroom();
		Ramesh r=new Ramesh(b);
		Suresh s=new Suresh(b);
		r.start();
		s.start();
				
	}

}
class Ramesh extends Thread
{
	Bathroom b;

	public Ramesh(Bathroom b) {
		
		this.b = b;
	}
	public void run()
	{
		b.bathroomprocces("Ramesh"); //This is synchronynized
//		b.enterRoom("Ramesh");
//		b.takebath("Ramesh");//This is not synchronization
//		b.exitRoom("Ramesh");
	}
	
	
}
class Suresh extends Thread
{
	Bathroom b;

	public Suresh(Bathroom b) {
		
		this.b = b;
	}
	
	public void run()
	{
		b.bathroomprocces("Suresh"); //This is synchronynized
//		b.enterRoom("Suresh");
//		b.takebath("Suresh");  //This is not synchronization
//		b.exitRoom("Suresh");
	}
	
	
}
class Bathroom
{
	synchronized void bathroomprocces(String name)  //This is synchronization
	{
		enterRoom(name);
		takebath(name); 
		exitRoom(name);
		
	}
	void enterRoom(String name)
	{
		System.out.println(name+" is entered in bathroom");
		
	}
	
	void takebath(String name)
	{
		System.out.println(name+" is taking bath");
	}
	
	void exitRoom(String name)
	{
		System.out.println(name+" is exiting the bathroom");
	}
	
}