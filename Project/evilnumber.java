/*AN EVIL NUMBER IS A POSITIVE WHOLE NUMBER WHICH HAS EVEN NUMBER OF ONES IN ITS BINARY EQUIVALENT. EG: BINARY EQUIVALENT OF 9 IS 1001 WHICH CONTAINS EVEN NUMBER OF ONES. SO IT IS AN EVEN NUMBER.
DESIGN A PROGRAM TO ACCEPT A POSITIVE WHOLE NUMBER "N" WHERE N>2 AND N<100. FIND THE BINARY EQUIVALENT AND DISPLAY WHETHER IT IS EVIL OR NOT.*/


import java.util.*;			//calling util package
class evilnumber
{
	public static void main(String arg[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a positive number between 2 and 100");
		int N=sc.nextInt();
		int num_copy=N;
		int bin=0;		//variable to store the binary value of the number
		int d,count=0;		

		do			//loop to find the binary value of the number
		{
			d=N%2;
			bin=bin+d*(int)Math.pow(10,count);
			N=N/2;
			count++;
		}while(N!=0);



		do			//loop to find the number of ones in the binary number
		{
			d=bin%10;

			if(d==1)
			count++;

			bin=bin/10;
		}while(bin!=0);

		if(count%2==0)		//checking if it is an evil number
		System.out.println( num_copy+" IS EVIL NUMBER");

		else
		System.out.println( num_copy+" IS NOT AN EVIL NUMBER");
	
	}				//end of main function
}					//end of class

 