
package com.treeset;

import java.util.Arrays;
import java.util.TreeSet;

public class TreSetDemo 
{
	public static void main(String[] args) {
		
		TreeSet<Integer> tree=new TreeSet<>(Arrays.asList(1,2,3,4,5,6));
		System.out.println(tree);
		System.out.println(tree.descendingSet());
	}

}
