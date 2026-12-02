package lamdaExpression;

public class LamdaDemo 
{
	public static void main(String[] args) {
		Calculator c=new Casio();
		c.add(10, 20);
	}
}
interface Calculator
{
	void add(int a,int b);
}
class Casio implements Calculator  
{
	public void add(int a,int b)   
	{
		System.out.println("Sum is: "+(a+b));
	}
}