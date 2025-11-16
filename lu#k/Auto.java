import java.util.*;
public class Auto
{
public static void main(String args[])
{
Scanner kb=new Scanner(System.in);
System.out.println("enter  a no");
int m=kb.nextInt();
System.out.println("enter  a no");
int n=kb.nextInt();
int sq,d1,d2,flag=0,count=0;
int no;
if(m<=2000&&n<=2000&&m<n)
{
System.out.print("The automorphic no.s are:");
for(int i=m;i<=n;i++)
{
no=i;
sq=i*i;
do
{
d1=no%10;
d2=sq%10;

if(d1!=d2)
{
flag=1;
break;
}

no=no/10;
sq=sq/10;
}while(no!=0);

if(flag==0)
{
count++;
System.out.print(i+",");
}
}
System.out.print("The frequency is"+count);
}
else
System.out.println("out of range");
}
}
