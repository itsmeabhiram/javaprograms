/*   5.check if a number is Reversible prime or not.
      a number is Reversible prime if it has 3 or 9 on either ends and must also be a prime number
      reversed and otherwise.     */ 



import java.util.*;
public class Reversibleprime
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter the number to be checked");
int no=sc.nextInt();
boolean b3=endswith3or9(no);
if(b3==true)
{
boolean b=isrevprime(no);
int r=rev(no);
boolean b2=isrevprime(r);
if(b==true && b2==true)
{
System.out.println("The number is Reversible Prime");
}
else
{
System.out.println("The number is not Reversible Prime");
}
}
else
{
System.out.println("The number is not Reversible Prime");
}
}
 


public static boolean endswith3or9(int no)
{
int d=no%10;
if(d==3||d==9)
return true;
else
{
do
{
no=no/10;
d=no%10;
}while(no!=0);
if(d==3||d==9)
return true;
else
return false;
}
}

public static boolean isrevprime(int no)
{
int d= no%10;
int count=0;
for(int i=2;i<no;i++)
{
if(no%i==0)
{
count++;
break;
}
}
if(count==0&&(d==3||d==9))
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

