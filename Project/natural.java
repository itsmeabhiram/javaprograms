/*Read an integer n(which can be atmost 50).Now read n integers one by one and store them in
an array indexed from 0 to n-1.Rearrange the integers in the following ways:
Find the maximum value in data and put it in the centre of the array,i.e,n/2,find the next largest value 
and put it to its right, and then the next largest and put it to its left and so on alternating right and left
until all the integers of the array have been arranged.


Example: 7,3,1,6,4,2,5 and after rearranging:
                1,3,5,7,6,4,2.
*/

import java.util.*;
class natural
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter the number of elements to be inserted");
int  n=sc.nextInt();					//size of the array
int a[]=new int[n];					//array for entering the elements
int b[]=new int[n];					//array for displaying the output
int temp;						//to store a value temporarily
int sign=1;						//for altenate + and -
int m,d,h;						//variables required to run the program
h=n/2;
m=0;
d=0;
System.out.println("Enter the elements");
for(int i=0;i<n;i++)
{
a[i]=sc.nextInt();
}
for(int i=0;i<=n-1;i++)					//sorting the array in decreasing order
{
for(int j=0;j<=n-2-i;j++)
{
if(a[j]<a[j+1])
{
temp=a[j];
a[j]=a[j+1];
a[j+1]=temp;
}
}
}

for(int i=0;i<n;i++)
{
sign=sign*-1;
h=h+sign*i;
b[h]=a[i];
}

System.out.println("The output is");
for(int i=0;i<n;i++)					//for diplaying the output
{
System.out.println(b[i]);
}

}							//end of main function
}							//end of class

