import java.util.*;
class ninety
{
public static void main(String arg[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter the number of rows and columns greater than 2 and less than 10");
int m=sc.nextInt();
if(m<=2||m>10)
{
System.out.println("INVALID INPUT");
}

int i,j,k;

int a[][]=new int[m][m];
System.out.println("Enter the number in array");

for(i=0;i<m;i++)
{
for(j=0;j<m;j++)
{
a[i][j]=sc.nextInt();
}
}

for(i=0;i<m;i++)
{
for(j=0;j<m;j++)
{
System.out.print(a[i][j]+"\t");
}
System.out.println();
}
System.out.println();

int c[][]=new int[m][m];


int b[]=new int[m];

for(i=0;i<m;i++)
{
for(j=0;j<m;j++)
{
b[j]=a[i][j];
}
for(k=0;k<m;k++)
{
c[k][m-1-i]=b[k];
}
}

for(i=0;i<m;i++)
{
for(j=0;j<m;j++)
{
System.out.print(c[i][j]+"\t");
}
System.out.println();
}

}
}


