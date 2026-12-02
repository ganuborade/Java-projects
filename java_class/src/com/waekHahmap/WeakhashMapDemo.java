package com.waekHahmap;

import java.util.WeakHashMap;

public class WeakhashMapDemo 
{
	public static void main(String[] args) {
		WeakHashMap<String,String> map=new WeakHashMap<String,String>();
		String s=new String("1");//if we use HashMap gc will not able to remove the data
		map.put(s, "one");
		s=null;
		System.gc();
		System.out.println(map);
	}

}
