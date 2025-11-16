/*Write a program to declare a matrix of order (m*n).Both m and n must be greater than 2 and less than 10 and m indicates number of rows and n indicates number of columns.Allow the user to input positive integers into this matrix.Perform the following tasks on the matrix.
1.Calculate the sum of each row and store in its respective rows.
2.Calculate the sum of each column and store in its respective columns.
3.Display the original matrix,new matrix containing sum of each row and sum of each column in their respective row and column.*/

import java.util.*;
class sumcoro
{
public static void main(String arg[])
{
System.out.println("enter the two numbers less than 10 and greater than 2");
Scanner sc=new Scanner(System.in);
int m=sc.nextInt();
int n=sc.nextInt();
int a[][]=new int[m][n];

int i,j,k;

System.out.println("Enter positive integers.");

	for(i=0;i<m;i++)		//loop to enter the array elements
	{
		for(j=0;j<n;j++)
		{
		a[i][j]=sc.nextInt();	
		}	
	}

int sumc=0;
int sumr=0;
int r=0;
int c=0;

for(i=0;i<m;i++)
{
	sumc=0;
	sumr=0;
		for(j=0;j<n;j++)		//loop to find sum of coloumn elements
		{
		r=a[i][j];
		sumc=sumc+r;
		System.out.print(a[i][j]+"\t");
		}

	System.out.print(sumc+"\t");
	System.out.println();
}

for(i=0;i<m;i++)
{
	sumr=0;
		for(j=0;j<n;j++)		//loop to find the sum of row elements
		{	
		c=a[j][i];
		sumr=sumr+c;
		}
	System.out.print(sumr+"\t");
}

}
}


