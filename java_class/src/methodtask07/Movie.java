package methodtask07;
import java.util.Scanner;
public class Movie {

	Scanner sc=new Scanner(System.in);
	
	int rlYear=sc.nextInt();
	
	String title=sc.next();
	public static void main(String[]args)
	{
	
		System.out.print("Enter year of release and movie name: ");
		Movie a=new Movie();
		a.displayDetails();
		a.updateReleaseYear(1975);
		System.out.println("After updating");
		a.displayDetails();
		a.checkAwardWinner(2025);
		
		
		
	}
	
	public void displayDetails()
	{
		System.out.print(rlYear+"  ");
		System.out.println(title+"  ");
	}
	
	public void updateReleaseYear(int newReleaseYear)
	{
		rlYear=newReleaseYear;
		
	}
	public void checkAwardWinner(int currentYear)
	{
		if (rlYear <= currentYear - 20) {
            System.out.println("Is the movie an award winner? true");
        } else {
            System.out.println("Is the movie an award winner? false");
        }
	}
}
