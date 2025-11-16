/*An emrip number is a number which is prime backward and forwards. eg 13 is an emrip number because 13 and its reversed word 31 is also a prime number.*/


import java.util.*;
class Emrip2
{
public static void main(String arg[])
{
Scanner sc=new Scanner(System.in);
int n1=sc.nextInt();
int n2;
int n4=n1;
int c1=0;
int i,n3=0,c2=0;

for(i=1;i<=n1;i++)
{
  if(n1%i==0)
     {
	c1++;
     }
}

   if(c1==2)
    {
	do
	    {
	      n2=n1%10;
	      n3=n3*10+n2;
	      n1=n1/10;
	      }while(n1!=0);
	
	for(i=1;i<=n3;i++)
	{
	  if(n3%i==0)
	c2++;
	}
	if(c2==2)
	System.out.println(n4+" is an emrip number");
	else
	System.out.println(n4+" is not emirp no");
   }

}
}




