package methodtask07;
import java.util.Scanner;
public class Task2 {

	
	public static void main(String[]args)
	{
	
		int msg=generateEnergy();
		
		if(msg>=500)
		{
			System.out.println("High Enrgy");
		}
		else if(msg>=400) {
			System.out.println("Low energy");
		}
		else {
		System.out.println("Low Energy"); 
		}
	
				
		
	}
	
	public static int generateEnergy()
	{
		Scanner sc=new Scanner(System.in);
		int steps=sc.nextInt();
		
		int energy=steps*5;
		return energy;
		
		
		
	}
}
