package vectorprogram;
import java.util.Collections;
import java.util.Scanner;
import java.util.Vector;
public class RotationVector 
{
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number of roration: ");
		int n=sc.nextInt();
		Vector<Integer> v1=new Vector<>();
		
		v1.add(1);
		v1.add(2);
		v1.add(3);
		v1.add(4);
		v1.add(5);
		
//		for(int k=1;k<n;k++)//left rotation
//		{
//			v1.addFirst(v1.removeLast());
//		}
//		System.out.println(v1);
		
		for(int k=1;k<n;k++)//right rotation
		{
			v1.addLast(v1.removeFirst());
		}
		System.out.println(v1);

	}
}
