 
 package lamdaExpression;

 public class Singlelinelamdaex 
 {
 	public static void main(String[] args) {
 		Calculator3 c=a->a*a;//single line lamda expresssion here return keword and brecec not compulsary
 		
 		System.out.println(c.sq(10));
 		
 	}
 }
 interface Calculator3
 {
 	int sq(int a);
 }
 
