/*  3.To check if a number is an odious or not.
an odious number is a number which has an odd number of 1 s in it's binary equivalent  */

import java.util.*;
public class odious
{

public static int convert(int no)
{
int n,bno=1;
do
{
n=no%2;
bno=bno*10+n;
no=no/2;
}while(no!=0);
bno=rev(bno);
bno=bno/10;
return bno;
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

public static boolean check(int bno)
{
int n,count=0;int bnod=bno;
do
{
n=bno%10;
if (n==1)
count++;
bn0=bno/10;
}while(n!=0);
if(count%2!=0&&bnod>0)
return true;
else
return false;
}

public static void main(String ar[])
{
Scanner sc=new Scanner (System.in);
System.out.println("Enter the number");
int dno=sc.nextInt();
int bno=convert(dno);
boolean o=check(bno);
System.out.println("The binary number for "+dno+"is"+bno);
}

}