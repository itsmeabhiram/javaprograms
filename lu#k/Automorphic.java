/*   7.  An Automorphic number is a positive integer (without leading zeroes) which is present on the right
             side of the square of that integer .Given two positive integers 'm' and 'n' where m<=2000 and 
             n<= 2000 and m<n . Write a program to determine and display automorphic integer from the range
              m to n(both inclusive)along with the count
               Sample output:
                                            m=20,n=2000
                                            The automorphic numbers are:25,76,376,625.
                                             Frequency of automorphic  numbers: */
import java.util.*;
class Automorphic
{
public static void main(String ar[])
{
Scanner sc=new Scanner(System.in);
System.out.print("Enter initial value");
int m=sc.nextInt();
System.out.print("Enter final value");
int n=sc.nextInt();
automorphic(m,n);
}



public static void automorphic(int m,int n)
{
int i,j,no,count=0;int c=1;
System.out.print("The automorphic numbers are:");
if(m<=2000&&n<=2000&&m<n)
{
for(i=m;i<=n;i++)
{
if(c!=0)
{
c=0;
if(check(i))
{
System.out.print(i);
count++;
}
}
else if(check(i))
{
System.out.print(","+i);
count++;
}
}
System.out.println();
System.out.println("Frequency of automorphic numbers ="+ count);
}
else
System.out.println("Out of range");
}



public static boolean check(int i)
{
int s,no,j=i;int count=0;
s=i*i;
do{
i=i/10;count++;
}while(i!=0);
no=(int)Math.pow(10,count);
if(j==(s%no))
return true;
else
return false;
}
}
      