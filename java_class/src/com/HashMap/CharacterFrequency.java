package com.HashMap;

import java.util.*;

public class CharacterFrequency
{
//    public static void main(String args[])
//    {
//        String str="programming";
//
//        HashMap<Character,Integer> map=new HashMap<>();
//
//        for(char ch:str.toCharArray())
//        {
//            map.put(ch,map.getOrDefault(ch,0)+1);
//        }
//
//        System.out.println(map);
//    }
    
//    public static void main(String args[])
//    {
//        String s="java python java oracle java python";
//
//        String arr[]=s.split(" ");
//
//        HashMap<String,Integer> map=new HashMap<>();
//
//        for(String word:arr)
//        {
//            map.put(word,map.getOrDefault(word,0)+1);
//        }
//
//        System.out.println(map);
//    }
	
	public static void main(String args[])
    {
        int arr[]={10,20,10,30,40,20,50};

        HashMap<Integer,Integer> map=new HashMap<>();

        for(int num:arr)
        {
            map.put(num,map.getOrDefault(num,0)+1);
        }

        System.out.println("Duplicate Elements");

        for(Map.Entry<Integer,Integer> e:map.entrySet())
        {
            if(e.getValue()>1)
            {
                System.out.println(e.getKey());
            }
        }
    }
}