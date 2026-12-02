package com.iosream;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

public class ExternilizationEx //externalization is full custom serialization
{
	public static void main(String[] args) 
	{
		
		
	}

}
 class Demo implements Externalizable
{
	 int s;
	int i;
	int j;
	public  Demo()
	{
		System.out.println("Auto");
	}

	public  Demo(int s,int i)
	{
		this.s=s;
		this.i=i;
		this.j=j;
		
	}
	@Override
	public void writeExternal(ObjectOutput out) throws IOException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
		// TODO Auto-generated method stub
		
	}
	
}