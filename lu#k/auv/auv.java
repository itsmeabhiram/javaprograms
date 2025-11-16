import java.util.*;
class auv
{
public static void main(String ar[])
{
Scanner sc=new Scanner(System.in);
int m=sc.nextInt();
int i,j,k,c=0;int temp;
int a[][]=new int[m][m];

for(i=0;i<m;i++)
{
for(j=0;j<m;j++)
a[i][j]=sc.nextInt();
}


System.out.println();
System.out.println();
System.out.println();

for(i=0;i<m;i++)
{
for(j=0;j<m;j++)
System.out.print(a[i][j]);
System.out.println();
}



for(i=0;i<m;i++)
{
for(j=0;j<m;j++)
{
for(k=m-1;k>=0;k--)
{
temp=a[i][k];
a[i][k]=a[i][c];
a[i][c]=temp;
c=m-1-k;
}
}
}







System.out.println();
System.out.println();
System.out.println();
for(i=0;i<m;i++)
{
for(j=0;j<m;j++)
System.out.print(a[i][j]);
System.out.println();
}



}
}
