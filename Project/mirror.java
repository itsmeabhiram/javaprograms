/*Write a program to declare a square matrix A [ ][ ]of order (M x M)where 'M' is the number of rows and the number of columns such that 'M' should be greator than 2 and less than 20.Allow user to input integers into this matrix.Display appropriate error message for an invalid input.Perform the following taskS:
1.Display the input matrix.
2.Create a mirror image of the inputted matrix.
3.Display the mirror image of the matrix.
Test your program for the following sample data and some random data:
Example 1:
Input :                                    Output:
        M=3                                    Original Matrix
       4    16   12                                   4   16   12 
       8    2    14                                   8    2    14                                    
       6    1     3                                   6    1     3 
                                                    Mirror Image Matrix
     
                                                         12   16   4
			  14    2    8  
			   3     1    6
Example 2:
Input :  		            Output:
M=22                                    Size out of range
*/

import java.util.*;				//invoking util package
class mirror
{
public static void main(String args[])		//main() function begins
{
Scanner sc=new Scanner(System.in);		//creating the Scanner class
System.out.println("Enter number of rows and columns of the  square matrix");
int M=sc.nextInt();				//inputing the size of the array

int A[][]=new int[M][M];//declaring the array 
int B[][]=new int[M][M];
if(M<2||M>20)  					//checking whether the size of the array is valid or not 
{
System.out.println("Size out of range");
}

else
{

System.out.println("Enter the elements");

for(int i=0;i<=M-1;i++)				//inputing the array elements
{
for(int j=0;j<=M-1;j++)
{

A[i][j]=sc.nextInt();
}      						//end of inner for loop
}     						//end of outer for loop



for(int i=0;i<=M-1;i++)    			//printing the array elements
{
for(int j=0;j<=M-1;j++)
{
System.out.print(A[i][j]+"  ");
}        					//end of inner for loop
System.out.println();
}       					//end of outer for loop


for(int i=0;i<=M-1;i++)				//finding the mirror image of the original matrix
{
int c=0;
for(int j=M-1;j>=0;j--)
{
B[i][c]=A[i][j];
c++;
}      						//end of inner for loop
System.out.println();
}     						//end of outer for loop


for(int i=0;i<=M-1;i++)				// printing the mirror image of the original matrix
{
for(int j=0;j<=M-1;j++)
{
System.out.print(B[i][j]+"  ");
}         					//end of inner for loop
System.out.println();
}        					//end of outer for loop
}      						//end of else block
}      						// main() function ends  
}     						//end of the class


