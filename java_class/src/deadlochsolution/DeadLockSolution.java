package deadlochsolution;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class DeadLockSolution {
	

	public static Lock lock =new ReentrantLock();//for solution for deadlock situation
	
	static class MyThread extends Thread
	{
		public void run()
		{
			
				lock.lock();   //Thread 0 or 1 get lock up to unlock not another thread access it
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
				lock.unlock();  //unlocking the lock then only use other thread
			}
		}
	}
	
	public static void main(String[] args)
	{
		
		MyThread t1=new MyThread();
		MyThread t2=new MyThread();
		
		t1.start();
		t2.start();
		
	}
}
