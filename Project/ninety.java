/*Write a program to declare a square matrix A[][] of order m*m where 'm' is the number of rows and number of columns, such that m must be greater than 2 and less than 10. Accept the value of m as user input. Display an appropriate message for an invalid input. Allow the user to input integers into this matrix. Perform the following tasks: 
(a) Display the original or input matrix
(b) Rotate the matrix 90 degree clockwise as shown below:

Original Matrix		Rotated Matrix
 1       2       3   		 7        4        1
 4       5       6		 8        5        2
 7       8       9		 9        6        3
*/

import java.util.*;			//calling util package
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

int A[][]=new int[m][m];		//declaring array
System.out.println("Enter the array elements");

for(i=0;i<m;i++)			//loop for entering the array elements
{
for(j=0;j<m;j++)
{
A[i][j]=sc.nextInt();
}
}

for(i=0;i<m;i++)			//loop for displaying the original array
{
for(j=0;j<m;j++)
{
System.out.print(A[i][j]+"\t");
}
System.out.println();
}
System.out.println();

int c[][]=new int[m][m];


int b[]=new int[m];

for(i=0;i<m;i++)			//loop for rotating the array 
{					
for(j=0;j<m;j++)			
{
b[j]=A[i][j];
}
for(k=0;k<m;k++)
{
c[k][m-1-i]=b[k];
}
}

for(i=0;i<m;i++)			//loop for displaying the rotated array
{
for(j=0;j<m;j++)
{
System.out.print(c[i][j]+"\t");
}
System.out.println();
}

}					//end of main function
}					//end of class


