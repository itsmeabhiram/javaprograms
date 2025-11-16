/*Consider the sequence of natural numbers 1,2,3......
After removing all the 2nd element it gives the
Output-1,3,5,7,9
After removing every 3rd number,it produces the 
Output-1,3,7,9.
This process continues indefenitely by removing 4th,5th,etc till a step value when no further removal is possible.
There are known as lucky numbers.
Write a program to generate lucky numbers less than the given natural numbers.

Sample input : n=10;
Output : The lucky numbers are 1,3,7.
  
Sample input : n=25;
Output : The lucky numbers are 1,3,7,13,19.
*/



import java.util.*;

class sequence
{

static int A[]=new int[10000];
static int size;

public static void main(String arg[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter the limit for the series");
size=sc.nextInt();
input(size);
int n=2;
boolean b=true;

	while(b)		//to choose the nth number to be removed
	{
		b=delete(n);
		++n;
	}

display(A);
}

	static void input(int s)
	{

	int i,j=0;		//to find the range of numbers
	for(i=0;i<size;i++)
	A[i]=++j;

	//for(i=0;i<size;i++)
	//System.out.print(A[i]+" ");

	}


	static boolean delete(int n)
	{

	int c,j,i;

	for(c=0,i=n-1;i<size;i=i+n,++c)	//to delete the nth numbers
	A[i]=0;


	for(i=0;i<size;i++)	//to remove the zeroes and to move up the next digits of the series
	{
		if(A[i]==0)
		{
			for(j=i;j<=size-2;j++)
			A[j]=A[j+1];

		A[size-1]=0;
		size--;
		}
	}


	if(c==0)
	return(false);

	else
	return(true);
	}


	static void display(int a[])
	{
	System.out.println();

	System.out.println("size is "+ size);
	System.out.print("the lucky numbers are:  ");

	for(int i=0;i<size;i++)
	System.out.print(A[i]+"  ");

}
}
