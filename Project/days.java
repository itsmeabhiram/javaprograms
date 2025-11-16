/*Design a program to accept a day number (between 1 and 366), year(in 4 digits) frm the user to generate and display the corresponding date. Also accept'N'(1<=N<=100) from the user to compute amd display the future date corresponding to 'N' days after the generated date. Display an error message of the value of the day number,year and N are not within the time limit or not according to the condition.
Test your program for the following data and some random data.
Example :	INPUT:	DAY NUMBER	:	233
			YEAR		:	2008
			DATE AFTER(N)	:	17
		OUTPUT: 20TH AUGUST 2008 */

import java.util.*;			//calling util package
class days
{
	static int n[]={31,28,31,30,31,30,31,31,30,31,30,31};
	static String mn[]={"January","February","March","April","May","June","July","August","September","October","November","December"};
	static int yr;

public static void main(String arg[])
{
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the year");
	yr=sc.nextInt();

	int flag=0;

	if(yr%4==0||yr%400==0)		//to check if year is a leap year
	{
		flag=1;
		n[1]=29;
	}

	System.out.println("enter the day number");
	int no=sc.nextInt();

	if(no>366)
	System.out.println("error");

	calc(no);

	System.out.println("enter the number N");
	int no1=sc.nextInt();

	if(no1>100)
	System.out.println("error");

	int tot;
	int no2;

	if(flag==1)
	tot=366;

	else 
	tot=365;

	if(no+no1>tot)		//to check if the days of the succeeding year should be calculated
	{
		no2=(no+no1)-tot;
		yr++;
	}

	else
	no2=no+no1;

	calc(no2);

}				//end of main function

public static void calc(int no)
{ 
	String mn[]={"January","February","March","April","May","June","July","August","September","October","November","December"};

	int i=0;
	while(no>n[i])		//to calculate the date
	{
		no=no-n[i];
		i++;
		}

System.out.println(no+" "+mn[i]+" "+yr);
}

}				//end of class
