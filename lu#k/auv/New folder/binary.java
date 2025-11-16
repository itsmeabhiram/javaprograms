/*  2.To find the binary number of a decimal number  */

import java.util.*;
public class binary
{

public static int convert(int no)
{
int n,bno=1;
do
{
n=no%2;
bno=bno*10+n;
no=no/2;
}while(no!=0);
bno=rev(bno);
bno=bno/10;
return bno;
}

public static int rev(int no)
{
int n;
int noreverse=0;
do
{
n=no%10;
noreverse=noreverse*10+n;
no=no/10;
}while(no!=0);
return(noreverse);
}

public static void main(String ar[])
{
Scanner sc=new Scanner (System.in);
System.out.println("Enter the number");
int dno=sc.nextInt();
int bno=convert(dno);
System.out.println("The binary number for "+dno+"is"+bno);
}
}
