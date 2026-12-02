package thredinginjava;

public class Ex4 {
	public static void main(String[] args) throws InterruptedException
	{
		Thread01 t=new Thread01();
		t.start();
		t.interrupt();
		for(int i=0;i<=5;i++)
		{
			System.out.println("Hello");
			try
			{
				Thread.sleep(1000);
			}
			catch(InterruptedException e)
			{
				System.out.println(e.getMessage());
			}
		}
	}

}
class Thread01 extends Thread
{
	public void run()
	{
		try
		{
			for(int i=0;i<=5;i++)
			{
				System.out.println("Bye");
				Thread.sleep(2000);
				
			}
		}
		catch(InterruptedException e)
		{
			System.out.println("Thread 01 got interrupted");
		}
	}
}