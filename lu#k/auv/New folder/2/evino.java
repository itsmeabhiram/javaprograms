/*AN EVIL NUMBER IS A POSITIVE WHOLE NUMBER WHICH HAS EVEN NUMBER OF ONES IN IT'S BINARY EQUIVALENT. EG: BINARY EQUIVALENT OF 9 IS 1001 WHICH CONTAINS EVEN NUMBER OF ONES. SO IT IS AN EVEN NUMBER.
DESIGN A PROGRAM TO ACCEPT A POSITIVE WHOLE NUMBER "N" WHERE N>2 AND N<100. FIND THE BINARY EQUIVALENT AND DISPLAY WHETHER IT IS EVIL OR NOT.*/


import java.util.*;
class evino
{
public static void main(String arg[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter a positive number between 2 and 100");
int N=sc.nextInt();
int b=0;
int d,c=0;

do
{
d=N%2;
b=b+d*(int)Math.pow(10,c);
N=N/2;
c++;
}while(N!=0);



do
{
d=b%10;
if(d==1)
c++;
b=b/10;
}while(b!=0);

if(c%2==0)
System.out.println("Evil Number");
else
System.out.println("Not An Evil Number");
}
}

 