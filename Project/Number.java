/*Create a class Number with the following functions
int sumone(int no)
which takes a number and returns the sum of first two digits without counting the number of digits in the given number. 
int sumtwo(int no)
which takes a number and returns the sum of last two digits.
int check(int no)
which checks whether the number is homonumber or not. A number is homonumber if the sum of first two digits  is equal to the sum of last two digits.
if the number is homonumber return 1 otherwise return 0.*/


import java.util.*;		//calling util package
class Number
{
static int sumone(int no)	//function to find first two digits of the number
{
int n=no;
while(n>99)
n=n/10;

return(n/10+n%10);
}

static int sumtwo(int no)	//function to find last two digits of the number
{
no=no%100;
return(no/10+no%10);

}

static int check(int no)	//to check if sum of first two and last two digits are equal
{
int a=sumone(no);		//calling function sumone()
int b=sumtwo(no);		//calling function sumtwo()

if(a==b)
return(1);
else
return(0);

}

public static void main(String arg[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter the number");
int no=sc.nextInt();
int c=check(no);		//calling function check()
if(c==1)
System.out.println("HOMONUMBER");
else
System.out.println("NOT A HOMONUMBER");
}				//end of main function
}				//end of class