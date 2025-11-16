/*Prime palindrome number.The number should be both a prime number and a palindrome number.*/

import java.util.*;
class PPN
{
public static void main(String arg[])
{
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();
int a=n;
int d,i,m=0;
int c=0;
for(i=1;i<=n;i++)
{
if(n%i==0)
c++;
}
if(c==2)
{
	do
	{
	d=n%10;
	m=m*10+d;
	n=n/10;
	}
	while(n!=0);

if(m==a)
System.out.println("Prime palindrome number");
else
System.out.println("Not Prime palindrome number");
}
}
}