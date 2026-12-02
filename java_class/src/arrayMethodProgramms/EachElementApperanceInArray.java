
 	
	   package arrayMethodProgramms;
	   import java.util.Scanner;
	   public class EachElementApperanceInArray {
	   	
	   	public static void occranceOfeach(int []a)
	   	{
	   		for(int i=0;i<a.length;i++)
	   		{
	   			//01.check preivously present in the array or not
	   			
	   			boolean isPresent=false;
	   			for(int j=0;j<=i-1;j++)
	   			{
	   				if(a[j]==a[i])
	   				{
	   					isPresent=true;
	   					break;
	   				}
	   				
	   						
	   			}
	   				//01. if the element is preivously not present then count the occranc
	   			if(isPresent==false)
	   			{
	   				int count=0;
	   				for(int j=0;j<a.length;j++)
	   				{
	   					if(a[j]==a[i])
	   					{
	   						count++;
	   					}
	   				}
	   				//03. printa[i] of ocrrance
	   				System.out.println(a[i]+" is repeated "+count+" times");	
	   			}
	   				
	   				
	   				
	   		}
	   		
	   	}
	   	
	   	public static void main(String[]args)
	   	{
	   		Scanner sc=new Scanner(System.in);
	   		System.out.println("Enter the size of aaray:");
	   		int size=sc.nextInt();
	   		int a[]=new int[size];
	   		System.out.println("Enter the array elements one by one:");
	   		for(int i=0;i<a.length;i++)
	   		{
	   			a[i]=sc.nextInt();
	   		}
	   		occranceOfeach(a);
	   		
	   		sc.close();
	   	}

	   }
