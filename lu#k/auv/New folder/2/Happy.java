/*A happy number is a number in which the eventual sum of the square of digits is equal to 1.
E.G. 28=2*2+8*8=4+64=68=6*6+8*8=36+64=100=1*1+0*0+0*0=1. So 28 is a happy number.*/

import java.util.*;
class Happy
{
public static void main(String arg[])
{
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();
//int a=n;
int p;
int s=0;
int d;
     do
        {
	do 
	{
	d=n%10;
	p=d*d;
	s=s+p;
	n=n/10;
	}while(n!=0);
n=s;
s=0;
        }while(n>9);
if(n==1)
System.out.println("Happy number");
else
System.out.println("Not a Happy number");
}
}



	
	




