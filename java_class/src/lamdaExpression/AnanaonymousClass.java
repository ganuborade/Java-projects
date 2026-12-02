 package lamdaExpression;

 public class AnanaonymousClass 
 {
 	public static void main(String[] args) {
 		Calculatoor c=new Calculatoor()
 		
 		{
 		 	public void add(int a,int b)   //Ananaynomus class means no name class use before semicolan
 		 	{//but for every new object we have to create ananymous class block so better use simple class with implemnts interface
 		 		System.out.println("Sum is: "+(a+b));
 		 	}

			
			public void sub(int a, int b) {
				
				System.out.println("Diff is: "+(a-b));
			}
 		 };
 		 
 		 
 		c.add(10, 20);
 		c.sub(12, 10);
 	}
 }
 interface Calculatoor
 {
 	void add(int a,int b);
 	void sub(int a,int b);
 }
 
