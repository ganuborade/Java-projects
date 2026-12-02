package thredinginjava;

public class WaitandNotifydeadlock 
{

	public static void main(String[] args) throws InterruptedException {
		
		Thread02 t=new Thread02();
		t.start();
		Thread.sleep(8000);//its depends upon time which we will give to other thrwads
		synchronized(t)
		{
					System.out.println("main thread will wait for thread02");
					t.wait();
		}
		
		for(int i=1;i<=5;i++)
		{
			System.out.println("Hello");
			Thread.sleep(1000);
		}

		
		
	}
}
class Thread02 extends Thread
{
	public void run()
	{
		try
		{
			for(int i=1;i<=5;i++)
			{
				System.out.println("Bye");
				Thread.sleep(1000);
			}
			
			
			synchronized(this)
			{
				System.out.println("Notify others thread");
				this.notifyAll();
			}
			
		}
		catch(InterruptedException e)
		{
			System.out.println(e.getMessage());
		}
		
		System.out.println("Thread 02 terminated");
	}
}