package com.que;


import java.util.PriorityQueue;

public class proQuoppsQs1 
{
	public static void main(String[] args) 
	{
		
		HospitalService appolo=new HospitalService();
		
		appolo.addPatient(new Patient(101, "Mohan", 1, System.currentTimeMillis()));
		appolo.addPatient(new Patient(102, "Lakshi", 8, System.currentTimeMillis()));
		appolo.addPatient(new Patient(103, "Aaditi", 5, System.currentTimeMillis()));
		appolo.addPatient(new Patient(104, "Rahul", 7, System.currentTimeMillis()));
		appolo.addPatient(new Patient(105, "satyam", 3, System.currentTimeMillis()));
		
		while(!appolo.queue.isEmpty())
		{
			
			System.out.println(appolo.queue.poll());
		}
		
	

}
}
class HospitalService
{
	PriorityQueue<Patient> queue;

	public HospitalService() {
		
		queue = new PriorityQueue<Patient> ((o1,o2)->
		{
			if(o2.getServity()==o1.getServity())
			{
				return (int) (o1.getTime()-o2.getTime());
			}
			return o2.getServity()-o1.getServity();
		});
			
	}
	
	
	public void addPatient(Patient p) {
		System.out.println("pateint to be added is "+p.getName()+" to queue");
		queue.add(p);
	}


	public Patient tratNextPaitnet()
	{
		return queue.poll();
	}
	
	public Patient peeknextpatient()
	{
		return queue.peek();
	}
	
	public boolean isempt()
	{
		return queue.isEmpty();
	}
}
class Patient
{
	private int id;
	private String name;
	private int servity;
	private long time;
	public Patient(int id, String name, int servity, long time) 
	{		
		this.id = id;
		this.name = name;
		this.servity = servity;
		this.time = time;
	}
	
	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public int getServity() {
		return servity;
	}

	public long getTime() {
		return time;
	}

	@Override
	public String toString() {
		return "Patient [id=" + id + ", name=" + name + ", servity=" + servity + ", time=" + time + "]";
	}
	
	
}