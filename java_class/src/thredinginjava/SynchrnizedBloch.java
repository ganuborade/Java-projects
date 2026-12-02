 
 package thredinginjava;

 public class SynchrnizedBloch 
 {
 	public static void main(String[] args) {
 		
 		
 		Bathroom2 b=new Bathroom2();
 		Ramesh2 r=new Ramesh2(b);
 		Suresh2 s=new Suresh2(b);
 		r.start();
 		s.start();
 		
 		Interview itr =new Interview();
 		Ramesh2 re=new Ramesh2(itr);
 		Suresh2 se=new Suresh2(itr);
 		
 				
 	}

 }
 class Ramesh2 extends Thread
 {
 	Bathroom2 b;

 	Interview itr;

 	public Ramesh2(Interview itr) {
		
		this.itr = itr;
	}
 	public Ramesh2(Bathroom2 b) {
 		
 		this.b = b;
 	}
 	public void run()
 	{
 		b.bathroomprocces("Ramesh"); //This is synchronynized
// 		b.enterRoom("Ramesh");
// 		b.takebath("Ramesh");//This is not synchronization
// 		b.exitRoom("Ramesh");
 	}
 	
 	
 }
 class Suresh2 extends Thread
 {
 	Bathroom2 b;
 	Interview itr;

 	public Suresh2(Interview itr) {
		
		this.itr = itr;
	}

	public Suresh2(Bathroom2 b) {
 		
 		this.b = b;
 	}
 	
 	public void run()
 	{
 		b.bathroomprocces("Suresh"); //This is synchronynized
// 		b.enterRoom("Suresh");
// 		b.takebath("Suresh");  //This is not synchronization
// 		b.exitRoom("Suresh");
 	}
 	
 	
 	
 }
 class Interview extends Thread
 {
	 public void attendInterview(String name)
	 	{
	 		System.out.println("");
	 		System.out.println("");
	 		System.out.println("");
	 		System.out.println("");
	 		System.out.println("");
	 		System.out.println("");
	 		System.out.println("");
	 	}
	 	
 }
 class Bathroom2
 {
 	synchronized void bathroomprocces(String name)  //This is synchronization
 	{
 		enterRoom(name);
 		takebath(name); 
 		exitRoom(name);
 		
 	}
 	void enterRoom(String name)
 	{
 		System.out.println(name+" is entered in bathroom");
 		
 	}
 	
 	void takebath(String name)
 	{
 		System.out.println(name+" is taking bath");
 	}
 	
 	void exitRoom(String name)
 	{
 		System.out.println(name+" is exiting the bathroom");
 	}
 	
 }