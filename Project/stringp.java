/*Write a program to check if the given string is a palindrome. If palindrome, display the given string. If string is not a palindrome string, add the letters of the string excluding the last character to the word to make it a palindrome.
example:
Input: 
	pine
Output:
	pinenip */


import java.util.*;

class stringp
{
	public static void main(String arg[])
	{
	Scanner sc=new Scanner(System.in);
	System.out.println("ENTER THE STRING");
	String s=sc.next();
	String s2=reverse(s);
	String s5=" ";


		if(s.equalsIgnoreCase(s2))	//to check if the given string is a palindrome
	{
	System.out.print("GIVEN STRING IS ");
		System.out.print(s2);
	System.out.println(" AND IS A PALINDROME");
	}

		else				//to change the given string into a palindrome
		{
		String s4=s+s2.substring(1);
	System.out.print("NEW STRING IS ");
		System.out.println(s4);
		}
	}


	public static String reverse(String s)	//to find the reverse of the string except for the last character
	{
	String s3="";
		for(int i=s.length()-1;i>=0;i--)
		s3=s3+s.charAt(i);
	return(s3);
	}

}