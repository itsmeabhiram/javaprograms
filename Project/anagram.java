/*Write a program to check whether two strings are anagrams or not. Two strings are anagrams if they are formed of the same letters.
eg: POT and TOP are anagrams.*/

import java.util.*;	//calling util package
class anagram
{
public static void main(String arg[])
{
Scanner sc= new Scanner(System.in);
System.out.println("ENTER THE TWO STRINGS");
String s1=sc.next();
String s2=sc.next();

int i,j,k;		//variables to execute loop
int count=0;		//variables to store the frequency of each letter in string1
int b=0;		//variables to store the frequency of each letter in string2
int f=0;		//flag variable
char ch;		//variable to store the letters

if(s1.length()==s2.length())	//check if length of each string is equal
{
for(i=0;i<=s1.length()-1;i++)	//loop to count the number of times each letter appears in each string
{
	ch=s1.charAt(i);

  	 	for(j=0;j<=s1.length()-1;j++)	
  	 	{
		if(ch==s1.charAt(j))
		++count;
 		}

   		for(k=0;k<=s2.length()-1;k++)	
   		{
		if(ch==s2.charAt(k))
		++b;
 		}

		if(count!=b)
		{
		f=1;
		break;
		}
	
}
if(f==1)
System.out.println("Not anagram");

else
System.out.println("Anagram");
}

else
System.out.println("Not anagram");



}//main function ending

}//class ending


