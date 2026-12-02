package com.java8;

public class Sealedclassdemo//java 17
{
	public static void main(String[] args) {
		
	}
}
sealed class Student1 permits Animal //permit to only given class exteds not any other
{
	
}
final class Animal extends Student1
{
	
}