/*   1. an Emirp number is a number which is prime backwards and forwards.
Eg 13 is emirp number and it's reversed number 31 is also a prime number  */
 
import java.util.*;
public class Emirp
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter the number to be checked");
int no=sc.nextInt();
boolean b=isprime(no);
int r=rev(no);
boolean b2=isprime(r);
if(b==true&&b2=true)
{
System.out.println("The number is Emirp");
}
else
{
System.out.println("The number is not Emirp");
}
}
 


public static boolean isprime(int no)
{
int count=0;
for(int i=2;i<no;i++)
{
if(no%i==0)
{
count++;
break;
}
}
if(count==0)
return(true);
else
return(false);
}


public static int rev(int no)
{
int n;
int noreverse=0;
do
{
n=no%10;
noreverse=noreverse*10+n;
no=no/10;
}while(no!=0);
return(noreverse);
}
}

