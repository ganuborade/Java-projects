 package lamdaExpression;

 public class RunnableInterfaceInlamda 
 {
 	public static void main(String[] args) {

 		Thread t1=new Thread(
 				()->{
 		 			for(int i=1;i<=5;i++)
 		 			{
 		 				System.out.println("hello");
 		 			}
 		 		});
 		
 		t1.start();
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
