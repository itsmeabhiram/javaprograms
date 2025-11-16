/* A class saddle is declared with the following details:
A double dimensional array of integers is created store the number of rows and number of cloumns input integers in the matrix a[][] of 'm' rows and 'm' columns. Find and print the saddle point from the matrix a[][]. A saddle point from any matrix is determined by finding the smallest element in a column which should be greatest in its corresponding row.

Example:
 Input:m=4
  
  Input Matrix
       1       2       3     4
       5       4       1     8
       8       6       9     5
       4       6       7     7
 
Output: THE SADDLE POINT IS 4 AND IS AT 0,3.*/



import java.util.*;
class saddle
{
	public static void main(String ar[])
	{
	Scanner sc=new Scanner(System.in);
	System.out.println("ENTER THE SIZES");
	int m=sc.nextInt();
	int n=sc.nextInt();
	int a[][]=new int[m][n];

	int k,i,j;
	int flag=0;
	System.out.println("ENTER THE ELEMENTS");

	for(i=0;i<m;i++)
	{
		for(j=0;j<n;j++)
		{
		a[i][j]=sc.nextInt();
		}
	}

	int small=0;
	int large=0;
	int pos=0;


	for(i=0;i<m;i++)
	{
		for(j=0;j<n;j++)
		{
			if(a[i][j]>large)
			{
			pos =j;
			}
		}

		small=a[0][pos];

		for(k=0;k<m;k++)
		{
			if(a[k][pos]<small)
			{
			flag=1;
			}
		break;
		}
	}

	if(flag==0)
	{
	System.out.println();
	System.out.println("THE SADDLE POINT IS" + small+ "AND IS AT "k+","+p);
System.out.println("AND IS AT " i+ ","+p);
System.out.println("AND IS AT " j+ ","+p);

	}

	else 
	{
	System.out.println("THERE IS NO SADDLE POINT IN THE MATRIX");
	}

	}
}


