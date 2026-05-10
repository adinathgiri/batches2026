import java.util.*;
public class StackDSApp
{
    public static void main(String x[])
	{  Stack<Integer> s =new Stack<Integer>();
	  do{
	   Scanner xyz  = new Scanner(System.in);
	   System.out.println("1:PUSH");
	   System.out.println("2:POP");
	   System.out.println("3:DISPLAY");
	   System.out.println("enter your choice");
	   int choice=xyz.nextInt();
	   switch(choice)
	   {
	      case 1:
		   
			   System.out.println("Enter value in stack");
			   int value=xyz.nextInt();
		       s.push(value);
		    
		  case 2:
		   boolean  result=s.isEmpty();
		   if(result)
		   {  System.out.println("Stack is empty");
		   }
		   else{
			  int val=s.pop();
			  System.out.println(val);
		   }
		  break;
		  case 3:
		   result=s.isEmpty();
		   if(result)
		   {  System.out.println("Stack is empty");
		   }
		   else{ //3 
			   for(int i=(s.size()-1); i>=0;i--)
			   { System.out.println(s.get(i));//s.get(2)
			   }
		   }
		  break;
		  case 4:
		   System.exit(0);
		  default:
		   System.out.println("Wrong choice");
	   }
	  
	  }while(true);//infinite time 
	}
}