/*Consider the sequence of natural no.s 1,2,3...After removing every 2nd no. it producesthe following sequence 1,3,5,7,9....After removing every 3rd no. it produces new sequence 1,3,7,9...This process continues indefinitely by removing 4th 5th....till a step value when no further removal is possible.These are known as lucky no.s.Write a program to generate lucky no.s less than the given natural no.
Sample output-n= 10.
output -lucky no.s are 1,3,7.*/

import java.util.*;
public class Seq
{static int s;
static boolean p;
public static void main(String args[])
{
Scanner kb=new Scanner(System.in);
System.out.println("enter size");
 s=kb.nextInt();
int a[]=new int[s];
int i;
for(i=0;i<s;i++)
{
a[i]=i+1;
}
int n=2;

do 
{
 p=delete(a,n) ;
 ++n;
}while(p);
for(i=0;i<s;i++)
System.out.print(a[i]+",");
}
public static boolean delete(int a[],int n)
{
 int count=0;

for (int i=n-1;i<s;i=i+n,++count)
{
a[i]=0;
  }
for(int i=0;i<s;i++)
{
if(a[i]==0)
 {
for(int j=i;j<s-1;j++)
{
a[j]=a[j+1];
}
a[s-1]=0;
--s;
--i;

}
}
if(count==0)
return false;
else 
return true;
}
}
  


  






