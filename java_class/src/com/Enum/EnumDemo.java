package com.Enum;

public class EnumDemo 
{
	
	public static void main(String[] args) 
	{
		
		TrafficLight tr=TrafficLight.RED;
		switch(tr)
		{
			case RED->System.out.println("RED light");
			case GREEN->System.out.println("GREEN light ");
			case YELLOW->System.out.println("YELLOW light ");
			
			
		}
		
		Direction dir=Direction.EAST;
		System.out.println(dir.getK());
		switch(dir)
		{
			case EAST->System.out.println("East Direction");
			case WEST->System.out.println("WEST Direction");
			case NORTH->System.out.println("NORTH Direction");
			case SOUTH->System.out.println("SOUTH Direction");
			
		}
		
		Direction []cons=dir.values();
		for(Direction d:cons)
		{
			System.out.println(d);
		}
		
		Direction dir1=Direction.valueOf("EAST");
		System.out.println("direction: "+dir1);
		
	}

}
enum TrafficLight
{
	RED,GREEN,YELLOW;
	
	
}

enum Direction
{
	EAST(10),WEST(20),NORTH(30),SOUTH(40);
	public int k;
	private Direction(int k)
	{
		this.k=k;
	}
	public int getK()
	{
		return k;
	}
	
}