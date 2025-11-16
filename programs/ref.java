//Program to illustrate exception handling
import java.io.*;       		     	  //invoking the io package
import java.util.*;     		       	 //invoking the util package
class ref
{
public static void main(String ar[])              // main()function begins 
{
Scanner sc=new Scanner(System.in);     //scanner class
int a,b,c;//declaring variables
a=0;//Initialising the variables
b=0;
try
{
a=sc.nextInt();     		              //inputing the values
b=sc.nextInt();
}
catch(Exception e)
{
System.out.println("Enter integer values");
}
try
{
c=a/b;
}
catch(Exception e1)
{
System.out.println("The Denominator should not be zero");      //error message
}
finally
{
System.out.println("The program Ends");      //always executable statements
}
}		// main()function ends
}		//class ends
