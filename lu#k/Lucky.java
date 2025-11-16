/*   8.Cosider the sequence of natural numbers.After removing every second number,produce the sequence.After removing every third number,produce the sequence.Continue producing the sequence by removing fourth,fifth....and so on,till a step value when no further removal of any element is possible and sequence remain unchanged.These are known as Lucky Numbers.Write a program to generate and print Lucky Numbers less than a given natural number n(where n<=50).
Sample Input:n=25
Output:  The lucky numbers less than 25 are:
1 3 7 13 19*/


import java.util.*;
public class Lucky
{
public static void main(String ar[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter the limit");
int no=sc.nextInt();
luckyNo(no);
}



public static void luckyNo(int no)
{
int i,j,size;
size=no;
int c=1;
int A[]=new int[no];
for(i=0;i<no;i++)
{
A[i]=(i+1);
}

System.out.println("The lucky numbers less than "+no+" are:");

while(size>c)
{
c++;

for(i=c-1;i<size;i=i+c)
{
A[i]=0;
}
for(i=0;i<size;i++)
{
if(A[i]==0)
{
for(j=i;j<size-1;j++)
A[j]=A[j+1];
A[size-1]=0;
size--;
}
}

}

System.out.print("1");

for(i=1;i<size;i++)
System.out.print(","+A[i]);

}

}