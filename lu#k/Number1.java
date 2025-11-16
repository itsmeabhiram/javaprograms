/*create a class number with the following functions 
int sumone(int no) which takes a number and returns the sum of first two digits without counting the number of digits in the given number . 
int sumtwo(int no) which takes a number and returns the sum of last two digits 
int check(int no) which checks whether the number is homonumber or not. A number is homonumber if sum of first two digits is equal to sum of last two digits. 
                         If the number is homonumber it returns one else returns zero*/  
import java.util.Scanner;
public class Number1
{
static int d,s=0,s1=0;
public static int sumone(int no)//returns the sum of last 2 digits
{
while(no>99)
{
no=no/10;
}
d=no%10;
s=s+d;
no=no/10;
s1=s+no;

return(s1);

}
public static int sumtwo(int no)//returns the sum of last 2 digits
{
no=no%100;
return(no%10+no/10);
}
public static int check(int no)//check whether the number is homonumber or not
{
int first=sumone(no);
int sec=sumtwo(no);
if (first==sec)//checks whether the sum of first 2 digits is equal to sum of last 2 digits
return 1;
else 
return 0;
}
public static void main(String args[])
{
Scanner kb=new Scanner(System.in);
System.out.println("enter number");
int no=kb.nextInt();
int homo=check(no);
if(homo==1)
System.out.println(" It is a homonumber");
else 
System.out.println("It is not a homonumber");
}
}