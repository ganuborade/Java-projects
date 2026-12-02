package com.HashMap;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class SerilizationDemo 
{
	public static void main(String[] args) throws IOException, ClassNotFoundException 
	{
		
		
//		This is serializable
		Dog d1=new Dog();
		FileOutputStream fos=new FileOutputStream("F:\\ioStreamDemos\\dog.ser");
		ObjectOutputStream oos=new ObjectOutputStream(fos);
		oos.writeObject(d1);
		oos.close();
		
		
//		This is deserializable
		FileInputStream fis=new FileInputStream("F:\\ioStreamDemos\\dog.ser");
		ObjectInputStream ois=new ObjectInputStream(fis);
		Dog d2=(Dog) ois.readObject();
		System.out.println(d2.a);
		System.out.println(d2.b);
		ois.close();
	}

}
class Dog implements Serializable
{
	int a=10;
	int b=20;
}