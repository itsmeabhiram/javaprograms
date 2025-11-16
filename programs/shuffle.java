import java.util.*;
class shuffle
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Input range");
int r1=sc.nextInt();
int r2=sc.nextInt();
System.out.println("Input frequency");
int freq=sc.nextInt();
int p,i,j,f=0;
int A[]=new int[freq];

for(i=0;i<freq;)
{
p=(int)((Math.random()*(r2-r1))+r1);

for(j=0;j<i-1;j++)
{
if(p==A[j])
{
f=1;
break;
}
}

if(f==0)
{
A[i]=p;
i++;
}
f=0;
}


for(i=0;i<freq;i++)
{
System.out.println(A[i]);
}


}
}