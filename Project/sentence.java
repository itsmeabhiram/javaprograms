/* A sentence is terminated by either '.' or '!' or '?' followed by a space.
Input a piece of text consisting one or more sentences.
Assume that there will be a maximum of 10 sentences in a block.
Write a program to
[1] obtain the length of sentence(measured in words) and the frequency of vowels in each sentence.
[2]generate the output as shown below using the given data.

Sample data

INPUT:-HELLO! HOW  ARE YOU? HOPE EVERYTHING IS FINE. BEST OF LUCK.

OUTPUT:-	Sentence    	No. of vowels      No. of words
	     	1	         	 4   	 	    2
	     	2	         	 5	     	    3
	     	3	          	 8	            4
	     	4                   	 3	            3
*/

import java.util.*;

class sentence
{
public static void main(String arg[])
{
System.out.println("Enter the sentence in capital letters.");
Scanner sc=new Scanner(System.in);
String string1=sc.nextLine();
string1=string1+" ";
int k=0;
System.out.println("Sentence"+"\t"+"number of vowels"+"\t"+"number of words");

int i=0,j=0,countword=0,countvowel=0,countsentence=0,pos=0;
String s="";

for(i=0;i<=string1.length()-2;i++)	
{
	countword=0;
	countvowel=0;
	char ch=string1.charAt(i);

	if((ch=='!'||ch=='.'||ch=='?')&&string1.charAt(i+1)==' ')	//if structure to find the sentence
	{
	s=string1.substring(pos,i);
	s=s+" ";
	++countsentence;

		for(j=0;j<=s.length()-1;j++)				//loop to find the words
		{
		char c=s.charAt(j);
		if(c==' ')
		++countword;

			if(c=='A'||c=='E'||c=='I'||c=='O'||c=='U')	//if structure to find the vowels
			++countvowel;
		}


		pos=i+2;

System.out.println(countsentence+"\t\t\t"+countvowel+"\t\t\t"+countword);

System.out.println();
	}

}

}
}




