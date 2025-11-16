import java.util.*;
class Matrix
{
public static void main(String arg[])
{
Scanner sc = new Scanner(System.in);
System.out.println("Enter the value of M");
int M = sc.nextInt();
System.out.println("Enter the value of N");
int N = sc.nextInt();
if(M<2||N>7)
{
System.out.println("OUT OF RANGE");
}
else
{


int A[][] = new int[M][N];





int i,j,temp,s = 0;
System.out.println("Enter the array elements");
for(i=0;i<M;i++)
{
for(j=0;j<N;j++)
{
A[i][j] = sc.nextInt();
}
}

System.out.println("ORIGINAL MATRIX");


for(i=0;i<M;i++)
{
for(j=0;j<N;j++)
{
System.out.print(A[i][j] +"\t");
if(i==0 || j==0 || i==M-1 || j==N-1)
s=s+A[i][j];
}
System.out.println();
}



int b[]=new int[M*N];
int k=0;
for (i=0;i<M;i++)
{
for (j=0;j<N;j++)
{
b[k]=A[i][j];
k++;
}
}
System.out.println("SUM OF BOUNDARY ELEMENTS(UNSORTED) ="+s);
System.out.println();

for (i=1;i<b.length;i++)
{
for (j=0;j<b.length-i;j++)
{
if(b[j]<b[j+1])
{
temp=b[j];
b[j]=b[j+1];
b[j+1]=temp;
}
}
}

System.out.println("SORTED MATRIX");
k=0;
for (i=0;i<M;i++)
{
for (j=0;j<N;j++)
{
A[i][j] = b[k];
k++;
if(i==0 || j==0 || i==M-1 || j==N-1)
s=s+A[i][j];
}
}

for(i=0;i<M;i++)
{
for(j=0;j<N;j++)
{
System.out.print(A[i][j]+"\t");
}
System.out.println();
}

System.out.println("SUM OF BOUNDARY ELEMENTS(SORTED) ="+s);
System.out.println();

}
}
}