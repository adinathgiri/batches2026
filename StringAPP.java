import java.util.*;
public class StringAPP
{
    public static void main(String x[])
	{ 
	    String str1="abcde";
		String str2="abbce";
		
		char first[]=str1.toCharArray();
		char second[]=str2.toCharArray();
		  Arrays.sort(first); //abcde
		  Arrays.sort(second);//abcde
		boolean result = Arrays.equals(first,second);
		if(result)
		{ System.out.println("String is anagram");
		}
		else{
			System.out.println("String is not anagram");
		}
	}
	
}