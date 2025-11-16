import java.util.*;
class Disarium
{
public static void main(String arg[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter the number");
int n=sc.nextInt();
int m=n;
int p=0;
int c=0;
int d,s=0;

do
{
++p; 
d=n%10;
n=n/10;
}while(n!=0);

System.out.println(p);
n=m;

do  
{
d=n%10;
s=s+(int)Math.pow(d,p);
n=n/10;
--p;
}while(n!=0);

if(s==m)
System.out.println("the number is Disarium number");

else
System.out.println("the number is not Disarium number");

}
}