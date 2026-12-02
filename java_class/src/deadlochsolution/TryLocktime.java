package deadlochsolution;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class TryLocktime
{
	

	public static Lock lock =new ReentrantLock();//for solution for deadlock situation
	
	static class MyThread2 extends Thread
	{
		public void run()
		{
				
			try {
					if(lock.tryLock(5,TimeUnit.SECONDS)) //waiting for time
					{
						System.out.println(Thread.currentThread().getName()+" got the lock");
							System.out.println(Thread.currentThread().getName()+" is stared the exicution");
							Thread.sleep(2000);
							System.out.println(Thread.currentThread().getName()+" is fishees the exicution");
							
					}
					else
					{
						System.out.println(Thread.currentThread().getName()+" coudn't get lock");
					}
			} catch (InterruptedException e)
			{
				
				e.printStackTrace();
			}
			finally
			{
				System.out.println(Thread.currentThread().getName()+" is realising the lock");
				lock.unlock();
			}
		}
	}
	
	public static void main(String[] args)
	{
		
		MyThread2 t1=new MyThread2();
		MyThread2 t2=new MyThread2();
		
		t1.start();
		t2.start();
		
	}
}

