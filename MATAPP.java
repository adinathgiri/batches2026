import java.util.*;
public class MatApp
{  public static void main(String x[])
   {   Scanner xyz  = new Scanner(System.in);
	   int a[][]=new int[3][3];
	   System.out.println("Enter values in matrix");
	   for(int i=0; i<a.length; i++)
	   {
	       for(int j=0; j<a[i].length; j++)
		   {  a[i][j]=xyz.nextInt();
		   }
	   }
	   System.out.println("display the matrix");
	    int ldsum=0,rdsum=0;
	    for(int i=0; i<a.length; i++)
	     { 
	       for(int j=0; j<a[i].length; j++)
		   {    
				if(i==j)
				{ldsum=ldsum+a[i][j];
				}
				if(j==2-i)
				{rdsum=rdsum+a[i][j];
				}
		       System.out.printf("%d\t",a[i][j]);
		   }
		 System.out.printf("\n");
	   }
	     System.out.println("Left diagonal sum is "+ldsum);
		 System.out.println("Right diagonal sum is "+rdsum);
   }
}