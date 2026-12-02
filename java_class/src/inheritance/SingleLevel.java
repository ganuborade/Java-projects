package inheritance;
import java.util.Scanner;
public class SingleLevel {
	
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		
		String name=sc.nextLine();
		int age=sc.nextInt();
		sc.nextLine();
		String breed=sc.nextLine();
		
		Dog d=new Dog(name,age,breed);
		d.displaydt();
		d.eat();
		d.bark();
	}
	

}
class Animal
{
	public String name;
	public int age;
	public Animal(String name,int age)
	{
		this.name=name;
		this.age=age;
	}
	
	public void displaydt()
	{
		System.out.println("Name : "+name);
		System.out.println("Age : "+age);
		
		
	}
	public void eat()
	{
		System.out.println("Animal is Eating");
	}
	
	
}
class Dog extends Animal
{
	public String breed;
	
	public Dog(String name,int age,String breed)
	{
		super(name,age);
		this.breed=breed;
	}
	
	public void displaydt()
	{
		super.displaydt();
		System.out.println("Breed : "+breed);
		
		
	}
	
	public void bark()
	{
		System.out.println("Dog is barking");
	}
}