 
 package deadlochsolution;

 import java.util.concurrent.locks.Lock;
 import java.util.concurrent.locks.ReentrantLock;

 public class DeadlocktryLock
 {
 	

 	public static Lock lock =new ReentrantLock();//for solution for deadlock situation
 	
 	static class MyThread1 extends Thread
 	{
 		public void run()
 		{
 			
 				
 			if(lock.tryLock())
 			{
 				System.out.println(Thread.currentThread().getName()+" got the lock");
 	 			try
 	 			{
 	 				System.out.println(Thread.currentThread().getName()+" is stared the exicution");
 	 				Thread.sleep(2000);
 	 				System.out.println(Thread.currentThread().getName()+" is fishees the exicution");
 	 				
 	 			} catch (InterruptedException e) {
 	 				
 	 				e.printStackTrace();
 	 			}
 	 			finally
 	 			{
 	 				System.out.println(Thread.currentThread().getName()+" is realising the lock");
 	 				lock.unlock();
 	 				
 	 			}
 			}
 			else
 			{
 				System.out.println(Thread.currentThread().getName()+" coudn't get lock");
 			}
 		}
 	}
 	
 	public static void main(String[] args)
 	{
 		
 		MyThread1 t1=new MyThread1();
 		MyThread1 t2=new MyThread1();
 		
 		t1.start();
 		t2.start();
 		
 	}
 }
