 
 package lamdaExpression;

 public class LamdaExpressionDemo 
 {
 	public static void main(String[] args) {
 		Calculator2 c=(a,b)-> //lamda expression shortcut for implementing the fucntional interface
 		{
 			System.out.println("Sum is: "+(a+b));
 		};//if it is single line implementation then bresec also not compulsary
 		
 		c.add(10, 20);
 	}
 }
 interface Calculator2
 {
 	void add(int a,int b);
 }
 