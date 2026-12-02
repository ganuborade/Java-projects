
public class WaitAndNotify {

	public static void main(String[] args) throws InterruptedException {
		
		Thread02 t=new Thread02();
		t.start();
		//Thread.sleep(8000);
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
			for(int i=1;i<=5;i++)
			{
				System.out.println("Hi");
				Thread.sleep(1000);
			}
		}
		catch(InterruptedException e)
		{
			System.out.println(e.getMessage());
		}
		
		System.out.println("Thread 02 terminated");
	}
}