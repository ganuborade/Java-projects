
package com.HashMap;

import java.beans.Transient;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class Serilizazableex 
{
	public static void main(String[] args) throws IOException, ClassNotFoundException 
	{
		
		
//		This is serializable
		Insta i1=new Insta();
		FileOutputStream fos=new FileOutputStream("F:\\ioStreamDemos\\dog.ser");
		ObjectOutputStream oos=new ObjectOutputStream(fos);
		oos.writeObject(i1);
		oos.close();
		
		
//		This is deserializable
		FileInputStream fis=new FileInputStream("F:\\ioStreamDemos\\dog.ser");
		ObjectInputStream ois=new ObjectInputStream(fis);
		Insta i2=(Insta) ois.readObject();
		System.out.println(i2.userName);
		System.out.println(i2.pwd);
		ois.close();
	}

}
class Insta implements Serializable
{
	 String userName="sam";
	 transient String pwd="Sam1234";  //transient is keyword is like hide var..not accesible 
}