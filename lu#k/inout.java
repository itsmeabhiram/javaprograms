/*WRITE A MENU DRIVEN PROGRAM TO INPUT A MATRIX AND DISPLAY THE OUTER AND INNER ELEMENTS SEPARAYELY AS PER USERS CHOICE.
EXAMPLE:
INPUT:  
5 3 7 1
2 4 0 9
1 8 5 1
6 2 7 1

OUTPUT:
  INNER MATRIX
  4 0
  8 5

  OUTER MATRIX
  5 3 7 1
  2       9
  1        1
  6 2 7 1



*/



import java.util.*;
class inout
{
static int m=4;
static int n=4;
static int a[][]=new int[m][n];

public static void main(String arg[])
{
Scanner sc=new Scanner(System.in);
System.out.println("ENTER THE ELEMENTS IN THE ARRAY");

for(int i=0;i<m;i++)
{
for(int j=0;j<n;j++)
{

a[i][j]=sc.nextInt();
}
}
System.out.println("ORIGINAL MATRIX");

for(int i=0;i<m;i++)
{
for(int j=0;j<n;j++)
{

System.out.print(a[i][j]+"\t");
}
System.out.println();
}

int ch;
do
{
/*System.out.println("1.INNER MATRIX");
System.out.println("2.outer matrix");
System.out.println("3.exit");
System.out.print("enter your choice");*/
ch=sc.nextInt();
switch(ch)
{
case 1:inner();
break;
/*case 2:outer();
break;
case 3:System.out.println("exit");
break;*/
default:System.out.println("invalid choice");
}
}while(ch!=3);

}


public static void inner()
{
for(int i=1;i<=m-2;i++)
{
for(int j=1;i<=n-2;j++)
System.out.print(a[i][j]+"\t");
}
System.out.println();
}

}

