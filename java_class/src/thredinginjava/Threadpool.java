package thredinginjava;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Threadpool {

	public static void main(String[] args) {
		ExecutorService service=Executors.newFixedThreadPool(5);//fixed size (size be any)of thread are performed tasks
		//ExecutorService service=Executors.newScheduledThreadPool(5);//(size be any)
		//ExecutorService service=Executors.newCachedThreadPool(); //depends upon task
		//ExecutorService service=Executors.newSingleThreadExecutor(); //only one thread perform all task
		for(int i=1;i<=6;i++)
		{
			service.execute(new Task());
		}
		
		service.shutdown();//without this thread wait forever so we need to write
	}
}
class Task implements Runnable
{
	public void run()
	{
		System.out.println(Thread.currentThread().getName()+" is exicuting the task");
	}
}