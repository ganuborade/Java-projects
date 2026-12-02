package com.stack;
import java.util.*;

public class PostStackPregram
{
    public static void main(String[] args)
    {
        String s = "2 3 1 * + 9 -";
        String []arr=s.trim().split(s);
        int result=0;
        Stack<Integer> stack = new Stack<>();

        for (String i:arr)
        {
            
            if (i.equals("+")||i.equals("-")||i.equals("*")||i.equals("/"))
            {
                int b=stack.pop();
                int a=stack.pop();
            
                switch (i)
                {
                    case "+" -> result=a + b; 
                    case "-" -> result=a - b;                   
                    case "*" ->result=a * b;                     
                    case "/" -> result=a / b;
                        
                }
                stack.push(result);
            }
            else
            {
            	stack.push(Integer.parseInt(i));
            }
        }

        System.out.println("Answer = " + stack.pop());
    }
}