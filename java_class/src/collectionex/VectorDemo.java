package collectionex;

import java.util.Arrays;
import java.util.List;
import java.util.Vector; //all must to import this package

public class VectorDemo //vectors can take multiple type of data it callled hetrogenius
{
	public static void main(String[] args)
	{
		Vector v=new Vector();// Row type defoult constructor//we can import vector and directly create vector object
		v.add(10);
		v.add(20);  //add() is the inbuilt method present in (collection class)1.0..its for anywhere use
		v.add(30); //addElemnt() method is same does same work (List class) 1.2..it is for obj
		v.add(40);
		v.add(1,100);
		System.out.println(v);
		
//		Vector v0=new Vector(); //row type  default size is 10
//		Vector v4=new Vector(20);//with given size 20 initiolize
//		Vector v5=new Vector(5,3); //first 5 size then increse by 3 only ..if we dont give 3 then it create double size
//		List<Integer> list=Arrays.asList(10,20,30,40,50); //we can crete vector obj with the help of list
//		
//		
//		Vector<String> v1=new Vector<>(); //String type
//		Vector<Integer> v2=new Vector<>(); //Integer type
//		Vector<Double> v3=new Vector<>(); //Double type
//		
		
		
		
	}
}
