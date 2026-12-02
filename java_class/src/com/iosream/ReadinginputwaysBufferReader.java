package com.iosream;

import java.io.BufferedReader;
import java.io.Console;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class ReadinginputwaysBufferReader //use only 1.BufferReader & 2.Scanner & 3.DataInputStream
{
	public static void main(String[] args) throws IOException {
		
		
		Scanner sc=new Scanner(System.in); //way  1 to read input //it is also slower it usege parser
		System.out.println("Enter job");
		String b=sc.nextLine();
		System.out.println("Name is: "+b);
		
		InputStreamReader ir=new InputStreamReader(System.in);
		BufferedReader br=new BufferedReader(ir);//way 2 faster //  it will not usege parser
		
		
		
		System.out.println("Enter name");
		String name=br.readLine();
		System.out.println("Name is: "+name);
		
	
		Console c=System.console(); //but it is slow way 3 to input getting
		System.out.println("Enter name");
		String s=c.readLine();
		System.out.println(s);
		
		int data=System.in.read();//way 4 but not use //using direct inputfilestream  not recommanded
		System.out.println(data);
		
		
		DataInputStream d=new DataInputStream(System.in);//way 5it is dipricate from java people
		
		System.out.println("Enter age");
		int mark=Integer.parseInt(d.readLine());//it will work but not use 
		System.out.println("mark is: "+mark);
	}

}
