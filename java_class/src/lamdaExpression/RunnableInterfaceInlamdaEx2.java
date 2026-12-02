  
 package lamdaExpression;

 public class RunnableInterfaceInlamdaEx2 
 {
 	public static void main(String[] args) {
 		
 		Runnable r=()->{
 			for(int i=1;i<=5;i++)
 			{
 				System.out.println("hello");
 			}
 		};
 		
 		Thread t=new Thread(r);
 		t.start();

 	}
 }
// class MyRun implements Runnable
// {
//
//	public void run() {
//		
//		for(int i=1;i<=5;i++)
//		{
//			System.out.println("hello");
//		}
//	}
//	 
// }
// 

