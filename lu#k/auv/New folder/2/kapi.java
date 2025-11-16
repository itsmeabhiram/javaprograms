/* A positive whole number 'n' that has 'd' number of digits is squared and split into two pieces: a right hand piece that has 'd' digits and a left hand piece that has remaining 'd' or 'd-1' digits. If the sum of two pieces is equal to the number, then 'n' is a Kaprekar number. The few Kaprekar numbers are 9,45,297.
EG. 1: 9 (here the value */
 import java.util.*;
class kapi
{
public static void main(String arg[])
{
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();
int s=n*n;
int m=n;
int r;
int c=0;
int  q;

do
{
c++;
r=n%10;
n=n/10;
}
while(n!=0);


int p=(int)Math.pow(10,c);
r=s%p;
s=s/p;
q=r+s;

if(m==q)
{
System.out.println("KAPREKAR NUMBER");
}
else
{
System.out.println("NOT KAPREKAR NUMBER");
}

}
}