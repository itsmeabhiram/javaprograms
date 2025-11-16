import java.util.*;
class auvauvauv
{
public static void main(String ar[])
{
Scanner sc=new Scanner(System.in);
int m=sc.nextInt();
int i,j,k,c=0;
int a[][]=new int[m][m];
int b[][]=new int[m][m];

for(i=0;i<m;i++)
{
for(j=0;j<m;j++)
a[i][j]=sc.nextInt();
}


for(i=0;i<m;i++)
{
c++;
for(j=0;j+c-1<m;j++)
b[i][j]=a[i][j+c-1];
for(k=c-1;k>=0;k--)
b[i][k]=a[i][m-1-k];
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

System.out.println();
System.out.println();
System.out.println();
for(i=0;i<m;i++)
{
for(j=0;j<m;j++)
System.out.print(b[i][j]);
System.out.println();
}



}
}
