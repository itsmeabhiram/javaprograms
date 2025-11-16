import java.util.*;
public class Last  
{
public static void main(String args[])
{
Scanner kb=new Scanner(System.in);
int A[][]=new int[4][4];
int i,j,temp;
System.out.println("Enter elements");
for(i=0; i<=3;i++)
{
for(j = 0; j<=3;j++)
{
A[i][j]=kb.nextInt();
}
}
int  k,h=1;
for(i=0;i<4;i++)
{
k=h;
while(k>0)
{
for(j=3;j>0;j--)
{
temp=A[i][j];
A[i][j]=A[i][j-1];
A[i][j-1]=temp;
}
    --k;
}
   ++h;
}
for(i=0;i<4;i++)
{
for(j=0;j<4;j++)
{
System.out.print(A[i][j]+"\t");
}
System.out.println();
   }
  }
   }
  