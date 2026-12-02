package cursers;

import java.util.Arrays;
import java.util.Enumeration;
import java.util.Vector;
import java.util.function.Consumer;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Spliterator;

public class EnumerationDemo 
{
	public static void main(String[] args) 
	{
//		Vector<Integer> v=new Vector<>(Arrays.asList(10,20,30,40));
		
//		Using for loop
//		for(int i=0;i<v.size();i++)
//		{
//			System.out.println(v.get(i));
//		}
		
		
//	1..using cursers(Enumeration) 
//		it is only for legecy classes/interfaces(stack,vector...java.1.0)
//		unidirectional
//		Enumeration<Integer> e=v.elements();
//		
//		while(e.hasMoreElements())
//		{
//			System.out.println(e.nextElement());
//		}
//		
//	2..using Itarator(java1.2)  
//		for all list interfacses	,
//		unidirectional,we can remove 
//		/3 methods( hasmoreelemets(),nextelemnts(),reomve())
		
//		Iterator<Integer> itr=v.iterator();
		
		//print objects
//		while(itr.hasNext())
//		{
//			System.out.println(itr.next());
//		}
//		
		//remove and print
//		while(itr.hasNext())
//		{
//			if(itr.next()>30)
//			{
//				itr.remove();
//			}
//		}
//		System.out.println(v);
		
//	3..using ListIterator interface..	(java 1.2) 
//		unidirectional
//		subinterface of Iterator+extra methods
//		Only for list interface(family)(arraylist,vector,linkedlist,stack)
//		9 methods(hasNext(),next(),nextindex(),hasPrevius(),preives(),previuesIndex(),remove(),set(),add())
		
		
//		IMP**...using Iterable interface. ,iterable(),for each loop() (java 1.5)
		
		
		
		
//	4...using Splitrator  interface it is iterator sub interface(***itrating and partishning****)
//		split and iteratorjava 1.8
//		like iterator only we can split the object.into **parts** and then iterate
//		all methods from iterator+tryAdvance(),forEachreaming,split()
		
		LinkedList<Integer> list=new LinkedList<>(Arrays.asList(10,7,24,15,42,9,6,31));
		
		Spliterator<Integer> itr=list.spliterator();
		
//		itr.forEachRemaining(new MyConsumer());//it is with using myConsumer class;;;;
		
//		itr.forEachRemaining(System.out::println);//***no need to myConsumer class or demo class direct we can print using method referance
		
		
//		itr.forEachRemaining(new Demo()::run);//using with demo clas

//		itr.forEachRemaining((Integer i)-> System.out.println(i));//**without anything only using lamba expression
		

	}

}
//class MyConsumer implements Consumer<Integer>
//{
	
//	public void accept(Integer t) {
//		System.out.println(t);
//		
//	}
//}
//class Demo
//{
//	public void run(Object t)
//	{
//		System.out.println("Run is exicuting..");
//	}
//}