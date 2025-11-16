/* A class rect defines a recursive function to factorial of the number. The details of the class are given below:
class name: rect
data members:
n-whole number whose factorial is required
r- store as integer
rec(): default constructor
void read(): to read the number n and r
int fact(int r): returns the factorial of the number using recursive technique
void factseries(): calculate and display the value of n!/(r!(n-r)!)
*/

import java.util.*;	//calling util package
class rect
{
int r,n;
Scanner sc =new Scanner(System.in);

rect()
{
r=0;
n=0;
}
void read()
{
System.out.println("Enter the values of r and n");
r=sc.nextInt();
n=sc.nextInt();
}

int fact(int r)		//function to find the factorial of the number
{
if(r==0)
return 1;
else
return(r*fact(r-1));
}

void factseries()	//function to find the factorial of n!/(r!(n-r)!)
{
double ans=fact(n)/(fact(r)*fact(n-r));
System.out.println(ans);
}

public static void main(String arg[])
{
rect ob=new rect();
ob.read();
ob.factseries();
}
}