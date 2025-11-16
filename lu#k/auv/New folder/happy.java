/*      4. A Happy number is a number in which eventual sum of the square of the digits is equal to 1
        28= 2*2 + 8*8  = 4+64= 68 = 6*6 +8*8 = 36 + 64 = 100= 1*1+0*0+0*0= 1 .so 28 is happy number.     */



import java.util.*;
class happy
{
public static void main(String ar[])
{
Scanner sc=new Scanner(System.in);
int no=sc.nextInt();
while(no>9)
no=squaresum(no);
if(no==1)
System.out.println("The number is a Happy number");
else
System.out.println("The number is a not a Happy number");
}



public static int squaresum(int no)
{
int d,sum=0;
do
{
d=no%10;
no=no/10;
sum=sum+d*d;
}while(no!=0);
return(sum);
}


}