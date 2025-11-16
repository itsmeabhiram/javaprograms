/*Write a Program in Java to input a number and check whether it is a Kaprekar number or not.

Note: A positive whole number ‘n’ that has ‘d’ number of digits is squared and split into two pieces, a right-hand piece that has ‘d’ digits and a left-hand piece that has remaining ‘d’ or ‘d-1’ digits.

If the sum of the two pieces is equal to the number, then ‘n’ is a Kaprekar number. The first few Kaprekar numbers are: 9, 45, 297 ……..

Example:  45

45*45 = 2025, right-hand piece of 2025 = 25 and left hand piece of 2025 = 20

Sum = 25 + 20 = 45, i.e. equal to the number. Hence, 45 is a Kaprekar number.
23 */
import java.util.*;			//calling util package
class kaprekar
{
	public static void main(String arg[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int n=sc.nextInt();
		int s=n*n;
		int m=n;		//copy value of variable
		int r=0;
		int c=0;
		int q=0;
		int h1=0;int h2=0;	//variable to store each half

		
		do			//to count the number of digits
		{
		c++;
		r=n%10;
		n=n/10;
		}while(n!=0);


		int p=(int)Math.pow(10,c);	//to divide the number into two halves and to find the sum of each half
		h1=s%p;
		h2=s/p;
		q=h1+h2;

		if(m==q)			
		{
		System.out.println("KAPREKAR NUMBER");
		}

		else
		{
		System.out.println("NOT KAPREKAR NUMBER");
		}

	
}						//end of main function
}						//end of class