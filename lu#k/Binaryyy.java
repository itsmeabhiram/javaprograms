
/*Write a program to find the binary number*/
import java.util.*;
public class Binaryyy
{
public static void main(String args[])
{
Scanner kb=new Scanner(System.in);
System.out.println("Enter a decimal number");
int n=kb.nextInt();
int digit,reverse=0,p=0;
while(n!=0)
{
digit=n%2;
reverse=reverse+digit*(int)Math.pow(10,p);
++p;
n=n/2;
}
System.out.println(reverse);
}
}
