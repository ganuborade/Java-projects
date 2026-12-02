package abstractClass;

public class DrinkSystem {
	public static void main(String[]args)
	{
//		Tea t=new Tea();
//		t.makeDrink();
//		
		Coffee c=new Coffee();
		c.makeDrink();
	}

}
abstract class Drink
{
	//Template method describe process of execution
	//Template method must be final
	final void makeDrink()  //Temple method pattern 
	{
		boilWater();
		addMainItem();
		poueIntoCup();
		addExtra();
	}
	
	 void boilWater()  //1 Compelate method
	 {
		 System.out.println("Water is boiling");
	 }
	 
	abstract void addMainItem(); //2 Abstrct method
	
	 void poueIntoCup()  //3 Compelate method
	 {
		 System.out.println("Poring into cup");
	 }
	 
	abstract void addExtra(); //4   Abstrct method
}
class Tea extends Drink
{
	void addMainItem()
	{
		System.out.println("Aading tea power");
	}
	void addExtra()
	{
		System.out.println("Adding sugur");
	}
}
class Coffee extends Drink
{
	void addMainItem()
	{
		System.out.println("Aadding coffee power");
	}
	void addExtra()
	{
		System.out.println("Adding milk");
	}
}