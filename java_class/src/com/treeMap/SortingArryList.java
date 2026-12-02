package com.treeMap;

import java.util.ArrayList;
import java.util.Collections;


public class SortingArryList
{
	public static void main(String[] args) 
	{
		ArrayList<Product> list=new ArrayList<Product>();
		list.add(new Product("Pencil",10,2020));
		list.add(new Product("Pen",50,2018));
		list.add(new Product("book",25,2026));
		
		Collections.sort(list,(o1,o2)->o1.price-o2.price);//using lamba ex
//		Collections.sort(list);//using normal
		System.out.println(list);
		
		
	}

}
class Product //implements Comparable<Product>
{
	String name;
	int price;
	int mfy;
	public Product(String name, int price,int mfy) {
		super();
		this.name = name;
		this.price = price;
		this.mfy=mfy;
	}

	@Override
	public String toString() {
		return "Product [name=" + name + ", price=" + price + ", mfy=" + mfy + "]";
	}

//	public int compareTo(Product o) {
//	
////		return this.mfy-o.mfy;//for asc order
//		return o.price-this.price;//for desc order
//	}
	
}