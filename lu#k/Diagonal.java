/*Write a program to create 4x4 matrix and display the sum of both the diagonal elements separately*/
import java.util.Scanner;
public class Diagonal
{
public static void main(String args[])
{
Scanner kb=new Scanner(System.in);
int a[][]=new int[4][4];
for(int i=0;i<4;i++)
{
for(int j=0;j<4;j++)
{
a[i][j]=kb.nextInt();
}
}
int i,j,sum1=0,sum2=0;
for(i=0;i<4;i++)
{
for(j=0;j<4;j++)
{
if(i+j==3)
{
sum1=sum1+a[i][j];
}
if(i==j)
{
sum2=sum2+a[i][j];
}
}
}
System.out.println(sum1);
System.out.println(sum2);
}
}

 