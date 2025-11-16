/*Write a program to create a 4*4 matrix and to display the sum of both the diagonal elements separately.*/

import java.util.*;
class Dia
{
public static void main(String arg[])
{
Scanner sc=new Scanner(System.in);
int a[][]=new int[4][4];
System.out.println("Enter the number in array");
int i,j;
for(i=0;i<4;i++)
{
for(j=0;j<4;j++)
{
a[i][j]=sc.nextInt();
}
}
int s1=0,s2=0;

for(i=0;i<4;i++)
{
for(j=0;j<4;j++)
{
if(i==j)
{
s1=s1+a[i][j];
}
}
}

for(i=0;i<4;i++)
{
for(j=0;j<4;j++)
{
if((i+j)==3)
s2=s2+a[i][j];
}
}

System.out.println(s1+"\t"+s2);
}
}