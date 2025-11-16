/*Write a program to create a 4x4 matrix and check is it symmetric or not.The matrix is symmetric if the contents of first column and first row are same ,second column and second row and so on.*/
import java.util.Scanner; //invoking util package
public class Symmetric 
{
public static void main(String args[])
{
Scanner kb=new Scanner(System.in);
int a[][]=new int[4][4];
System.out.println("Enter the elements");
for(int i=0;i<4;i++)
{
for(int j=0;j<4;j++)
{
a[i][j]=kb.nextInt();
}
}
int flag=0;
for(int i=0;i<4;i++)
{
for(int j=0;j<4;j++)
{
if(a[i][j]==a[j][i])
{
flag=1;
break;
}
}
}
if(flag==1)
System.out.println("The matrix is symmetric");
else 
System.out.println("The matrix is not symmetric");
}
}