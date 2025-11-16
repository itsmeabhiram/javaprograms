/*Display the binary number of the decimal number.*/

import java.util.*;
class dec
{
public static void main(String arg[])
{
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();
int n1=n;
int b=0;
int r,p=0;

do
{
r=n%2;
b=b+r*(int)Math.pow(10,p);
n=n/2;
p++;
}while(n!=0);
System.out.println(b);
}
}