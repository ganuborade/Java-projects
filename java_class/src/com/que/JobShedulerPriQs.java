package com.que;

import java.util.PriorityQueue;

public class JobShedulerPriQs 
{
	public static void main(String[] args) 
	{
		JobSheduler js=new JobSheduler();
		
		js.submitJob(new Job(11, "Water plants", 3, 10));
		js.submitJob(new Job(10, "Wash cars", 7, 30));
		js.submitJob(new Job(14, "Kid food", 10, 25));
		js.submitJob(new Job(11, "Iron dress", 3, 10));
		js.submitJob(new Job(11, "water plants", 6, 40));
		
		while(!js.queue.isEmpty())
		{
			
			System.out.println(js.queue.poll());
		}
	}

}
class JobSheduler
{
	PriorityQueue<Job> queue;
	
	public JobSheduler()
	{
		queue=new PriorityQueue<Job>((o1,o2)->
		{
			if(o1.getPriority()==o2.getPriority())
			{
				return o1.getExcutiontime()-o2.getExcutiontime();
			}
			return o2.getPriority()-o1.getPriority();
		});
	}
	
	public void submitJob(Job j)
	{
		System.out.println("job name to added is "+j.getJobname());
		queue.add(j);
	}
	
	public Job executeJob()
	{
		return queue.poll();
	}
	
	public Job nextJob()
	{
		return queue.peek();
	}
	
	public boolean isempt()
	{
		return queue.isEmpty();
	}
}
class Job
{
	private int jobid;
	private String jobname;
	private int priority;
	private int excutiontime;
	public Job(int jobid, String jobname, int priority, int excutiontime) {
		super();
		this.jobid = jobid;
		this.jobname = jobname;
		this.priority = priority;
		this.excutiontime = excutiontime;
	}
	
	@Override
	public String toString() {
		return "Job [jobid=" + jobid + ", jobname=" + jobname + ", priority=" + priority + ", excutiontime="
				+ excutiontime + "]";
	}
	public int getJobid() {
		return jobid;
	}
	public String getJobname() {
		return jobname;
	}
	public int getPriority() {
		return priority;
	}
	public int getExcutiontime() {
		return excutiontime;
	}
	
}