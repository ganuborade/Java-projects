  
 package thredinginjava;

 public class DaemonThraedAbnorallyterminated {

 	public static void main(String[] args) throws InterruptedException {
 		
 		Thread04 t=new Thread04();
 		t.setDaemon(true);
 		t.start();
 		
 		for(int i=1;i<=5;i++)
 		{
 			System.out.println("Hello");
 			Thread.sleep(1000);
 		}

 		
 		
 	}
 }
 class Thread04 extends Thread
 {
 	public void run()
 	{
 		try
 		{
 			for(int i=1;i<=10;i++)
 			{
 				System.out.println("Bye");//in daemon thread not fully exicuted
 				Thread.sleep(1000);
 			}
 			
 		}
 		catch(InterruptedException e)
 		{
 			System.out.println(e.getMessage());
 		}
 		
 		System.out.println("Thread 04 terminated");
 	}
 }