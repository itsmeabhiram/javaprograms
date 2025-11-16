/*Check whether a number is a happy number or not*/
import java.util.*;
public class Happyyy
{
public static void main(String args[])
{
Scanner kb=new Scanner(System.in);
System.out.println("Enter a no");
int a=kb.nextInt();
int d,s=0;
while(a>9)
{
while(a!=0)
{
d=a%10;
s=s+d*d;
a=a/10;
}
a=s;
s=0;
}
if(a==1)
System.out.println("happy no");
else
 System.out.println("not happy");
}
}



