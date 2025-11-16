import java.io.*;
import java.util.*;
class enasc
{
public static void main(String ar[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter the sentence in uppercase");
String s=sc.nextLine();
int i,j,p,sum,t,k,l,flag;

p=0;
flag=0;
String t1;
StringTokenizer st=new StringTokenizer(s);
for(k=0;k<s.length();k++)
{
if(Character.isLowerCase(s.charAt(k)))
{
flag=1;
}
}
if(flag==1)
{
System.out.println("INVALID INPUT");
}




l=st.countTokens();
String word[]=new String[l];
int str[]=new int[l];
for(i=0;i<l;i++)
{
word[i]=st.nextToken();
}


for(i=0;i<l;i++)
{
sum=0;
for(j=0;j<word[i].length();j++)
{
sum=sum+(int)((word[i].charAt(j)-64));
}
str[i]=sum;

}
for(i=0;i<l;i++)
{
System.out.println(word[i]+" : "+str[i]+"  ");
}

for(i=0;i<l;i++)
{

for(j=0;j<l-i-1;j++)
{
if(str[j]>str[j+1])
{
t=str[j];
str[j]=str[j+1];
str[j+1]=t;

t1=word[j];
word[j]=word[j+1];
word[j+1]=t1;
}
}
}

for(i=0;i<l;i++)
{
System.out.print(word[i]+" ");
}
}
}
