/*  9. A positive Whole Number "n" that has d number of digits is squared and split into two pieces a right hand peice that has d digits and a left hand piece that has d or d-1 digits .if the sum of two pieces is equal to the number it is Kaprekar number.eg.9,45,297 */ 

import java.util.*;
class kaprekar
{
public static void main(String ar[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter a positive Whole Number");
int n=sc.nextInt();
int d=count(n);
int chk=check(d,n);
if(chk==1)
System.out.println("The number is Kaprekar Number");
else
System.out.println("The number is not Kaprekar Number");
}

public static int count(int n)
{
int d=0;
while(n!=0)
{
n=n/10;
d++;
}
return d;
}


public static int check(int d,int n)
{
N=n*n;
int r=N%(int)(Math.pow(10,d));
int l=N/(int)(Math.pow(10,d));
int no=r+l;
if(no==n)
return 1;
else
return 0;
}
}