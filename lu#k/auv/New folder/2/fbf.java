import java.util.*;
class fbf
{
public static void main(String arg[])
{
Scanner sc=new Scanner(System.in);
int a[][]=new int[4][4];
System.out.println("Enter the array elements");
int i,j;

for(i=0;i<4;i++)
{
for(j=0;j<4;j++)
{
a[i][j]=sc.nextInt();
}
}

int t=0;
int n=1;
int h;

for(i=0;i<4;i++)
{
h=n;
while(h>0)
{
for(j=3;j>0;j--)
{
t=a[i][j];
a[i][j]=a[i][j-1];
a[i][j-1]=t;
}
--h;
}
++n;
}

for(i=0;i<4;i++)
{
for(j=0;j<4;j++)
{
System.out.print(a[i][j]+"\t");
}
System.out.println();
}

}
}

