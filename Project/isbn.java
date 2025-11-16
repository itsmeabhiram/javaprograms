/* Almost every book carry number called ‘The International Standard Book Number (ISBN)’ which is a unique number. By this number, we can find any book. It is a 10 digit number. 
The ISBN is legal if 1*digit1 + 2*digit2 + 3*digit3 + 4*digit4 + 5*digit5 + 6*digit6 + 7*digit7 + 8*digit8 + 9*digit9 + 10*digit10 is divisible by 11.

Example: For an ISBN "1259060977"
Sum = 1*10 + 2*9 + 5*8 + 9*7 + 0*6 + 6*5 + 0*4 + 9*3 + 7*2 + 7*1 = 209

Now divide it with 11 = 209%/11 = 0. If the resultant value will be Zero then it is a valide ISBN.

Write a program to:
(i) input the ISBN code as a 10-digit number
(ii) If the ISBN is not a 10-digit number, output the message Invalid Input and terminate the program
(iii) If the number is 10-digit, extract the digits of the number and compute the sum as explained above.*/

import java.util.*;					//calling util package
class isbn
{
	public static void main(String arg[])
	{
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the 10 digit number to be checked");
		long l=sc.nextLong();
		long m=l;
		long d=0,sum=0,d1=0,c=0;
		long n=1;

		
		do					//loop to calculate the number of digits
		{
		d1=m%10l;
		c++;
		m=m/10;
		}while(m!=0);

		if(c!=10)
		System.out.println("Invalid input");

		else
		{
			do				//loop to extract the digits of the number and compute the sum
			{
			d=l%10l;
			sum=sum+(n*d);
			n++;
			l=l/10;
			}while(l!=0);
	
			if(sum%11==0)			//check if number is isbn number
			System.out.println("ISBN");

			else
			System.out.println("NOT ISBN");
		}

	}						//end of main function
}							//end of class


