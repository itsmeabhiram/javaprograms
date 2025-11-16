/* A disarium number is a number whose sum of the digit raised to their respective position is equal to the number itself.
Example 1 : 135 is a disarium number.
	    1^1+3^2+5^3 = 135
Example 2 : 175 is a disarium number
	    1^1+7^2+5^3 = 175
Write a program in java to check if a given number is disarium number or not.*/

import java.util.*;							//calling util package
class Disarium
{
	public static void main(String arg[])
	{
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the number");
	int number=sc.nextInt();
	int num1=number;
	int p=0;							//pointer to store the position and to count the number of digits	
	int d,sum=0;	

		do							//to count the number of digits
		{		
		++p; 
		d=number%10;
		number=number/10;
		}while(number!=0);

		System.out.println(p);
		number=num1;

		do  							//to find the sum of the digits raised to their respective position 
		{
		d=number%10;
		sum=sum+(int)Math.pow(d,p);
		number=number/10;
		--p;
		}while(number!=0);

		if(sum==num1)						//to check is number is disarium
		System.out.println("THE NUMBER IS DISARIUM NUMBER");

		else
		System.out.println("THE NUMBER IS NOT DISARIUM NUMBER");

	}								//end of main function
}									//end of class