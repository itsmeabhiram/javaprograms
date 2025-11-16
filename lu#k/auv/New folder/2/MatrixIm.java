import java.util.*;
class MatrixIm
{
public static void main(String arg[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter the number of rows and columns of the array");
int r=sc.nextInt();
int c=sc.nextInt();
int a[][]=new int[r][c];
int i,j;

for(i=0;i<r;i++)
{
for(j=0;j<c;j++)
{
a[i][j]=sc.nextInt();
}
}
 int b[][]=new int[r][c];
int k;

for(i=0;i<r;i++)
{
for(j=c-1,k=0;j>=0;k++,j--)
{
b[i][k]=a[i][j];
}
}

for(i=0;i<r;i++)
{
for(j=0;j<c;j++)
{
System.out.print(b[i][j] +"\t");
}
System.out.println();
}
}
}