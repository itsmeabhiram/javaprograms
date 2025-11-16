/*      6.   To input a start limit S(>0) and lst limit L(>0). Print all prime triplets between S and L     */


import java.util.*;
public class Primetriplets
{


public static boolean isPrime(int no)
{
int count=0;
for(int i=2;i<no;i++)
{
if(no%i==0)
{
count++;
break;
}
}
if(count==0)
return(true);
else
return(false);
}


public static int isPrimeTriplet(int no)
{
if(isPrime(no)==true&&(isPrime(no+2)==true)&&isPrime(no+6)==true)
return 1;
else if(isPrime(no)==true&&(isPrime(no+4)==true)&&isPrime(no+6)==true)
return 2;
else
return 0;
}

public static void display(int s,int l)
{
for(int i=s;i<=l;i++)
{
if(isPrimeTriplet(i)==1)
System.out.println(i+"  "+(i+2)+"  "+(i+6));
else if(isPrimeTriplet(i)==2)
System.out.println(i+"  "+(i+4)+"  "+(i+6));
}
}

public static void main(String ar[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter first limit(<0)");
int s=sc.nextInt();
System.out.println("Enter last limit(<0)");
int l=sc.nextInt();
display(s,l);
}

}