package com.iosream;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class CustomizedSerilizationEc 
{
	public static void main(String[] args) throws IOException, ClassNotFoundException 
	{
		
//		This is custom serializable
		Account acc1=new Account();
		FileOutputStream fos=new FileOutputStream("F:\\ioStreamDemos\\Account.ser");
		ObjectOutputStream oos=new ObjectOutputStream(fos);
		oos.writeObject(acc1);
		oos.close();
		
//		This is custom DeSerializable
		FileInputStream fis=new FileInputStream("F:\\ioStreamDemos\\Account.ser");
		ObjectInputStream ois=new ObjectInputStream(fis);
		Account acc2=(Account) ois.readObject();
		System.out.println("UserName : "+acc2.userName+"\nPassWord : "+acc2.password);
		ois.close();
	}

}
class Account implements Serializable
{
	public String userName="Bhaskar";
	transient String password="Raj";
	private void writeObject(ObjectOutputStream oos) throws Exception
	{
		oos.defaultWriteObject();
		String epassword="123"+password+"atdalal";
		oos.writeObject(epassword);
	}
	
	
	private void readObject(ObjectInputStream ois) throws Exception
	{
		ois.defaultReadObject();
		String epassword=(String)ois.readObject();
		password=epassword.substring(3,6);
		
	}
}