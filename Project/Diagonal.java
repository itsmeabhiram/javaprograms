/*Write a program to create a 4*4 matrix and to display the sum of both the diagonal elements separately.*/

import java.util.*;			//calling util package
class Diagonal
{
public static void main(String arg[])
	{

	Scanner sc=new Scanner(System.in);
	int array[][]=new int[4][4];
	System.out.println("Enter the elements of the array");
	int i,j;

		for(i=0;i<4;i++)	//loop to initialise array
		{
			for(j=0;j<4;j++)
			{
			array[i][j]=sc.nextInt();
			}
		}


	int s1=0,s2=0;

		for(i=0;i<4;i++)	//loop to calculate the sum of elements of first diagonal
		{
			for(j=0;j<4;j++)
			{
			if(i==j)
			{
			s1=s1+array[i][j];
			}
		}
	}


		for(i=0;i<4;i++)	//loop to calculate the sum of elements of second diagonal
		{
			for(j=0;j<4;j++)
			{
			if((i+j)==3)
			s2=s2+array[i][j];
			}
		}
System.out.print("Sum of diagonal elements are ");
	System.out.println(s1+ "\t" +s2);
	}				//end of main function
}					//end of class