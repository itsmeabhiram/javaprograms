//prime palindrome
import java.util.*;
public class pp
{
static int d,r=0;
public static void prime(int n)
{
int count=0;
for(int i=1;i<=n;i++)
{
if(n%i==0)
count++;
}
if(count==2)
palin(n);
else 
System.out.println("not a prime no");
}
public static void palin(int n)
{
int temp=n;
while(n!=0)
{
d=n%10;
r=r*10+d;
n=n/10;
}
if(r==temp)
System.out.println("no is prime palindrome");
else 
System.out.println("no. is not prime palindrome");
}
public static void main(String args[])
{
Scanner kb=new Scanner(System.in);
System.out.println("enter number");
int n= kb.nextInt();
prime(n);}}
