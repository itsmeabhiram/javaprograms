import java.util.*;
class se
{
static int A[]=new int[10000];
static int size;
public static void main(String arg[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter the limit for the series");
size=sc.nextInt();
input(size);
int n=2;
boolean b=true;
while(b)
{
b=delete(n);
++n;
}
display(A);
}

static void input(int s)
{
int i,j=0;
for(i=0;i<size;i++)
A[i]=++j;

for(i=0;i<size;i++)
System.out.print(A[i]+" ");
}

static boolean delete(int n)
{
int c,j,i;
for(c=0,i=n-1;i<size;i=i+n,++c)
A[i]=0;

for(i=0;i<size;i++)
{
if(A[i]==0)
{
for(j=i;j<=size-2;j++)
A[j]=A[j+1];
A[size-1]=0;
size--;
}
}

if(c==0)
return(false);
else
return(true);
}

static void display(int a[])
{
System.out.println();
for(int i=0;i<size;i++)
System.out.print(A[i]+" ");
}
}
