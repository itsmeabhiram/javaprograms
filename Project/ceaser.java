/*Input a string having length l.l must be greator than 3 and less than 100.Ceasar Cipher is an encription technique implemented as thirteen places.Write a program to enter the a String and encode  the String using this method 

Input     :  Hello!How Are You?
Output  :  Urbbj!Ubj Ner Lbh.
*/
import java.util.*;			//invoking util package
class ceaser
{
public static void main(String ar[])	//main function
{
Scanner sc=new Scanner(System.in);	//scanner object
String s,s1="";				//the String variables required for the program
System.out.println("enter the String");
s=sc.nextLine();			//enter the String to be encrypted
char ch;//variable to extract character 
int i,a;//loop variables 
if(s.length()<3||s.length()>100)	//checking the limits
{
System.out.println("invalid");
}
else
{
for(i=0;i<s.length();i++)
{
ch= s.charAt(i);			//extracting the first character of the String
a=(int)ch;				//converting to integer
if(a>=65 && a<=90)			//checking the extend of upper case alphabets 
{
a=a+13;					//adding 13 to the change the alphabet
if(a>90)				//checking if it goes beyond 'Z'
{
a=a-26;					//subtracting 26 to get the required alphabet
}
s1=s1+(char)a;				//creating the ciphered string
}
else if(a>=97&&a<=122)			//checking the extend of  lower case alphabets
{
a=a+13;					//adding 13 to the letter
if(a>122)				//checking if it goes beyond  'z'
{
a=a-26;					//subtracting 26 to get the required alphabet
}
s1=s1+(char)a;				//creating the ciphered String
}
else
{
s1=s1+ch;				//adding special characters
}
}
System.out.println(s1);			//printing the ciphered String
}
}					//end of main function
}					//end of class
