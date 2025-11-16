/*An emrip number is a number which is prime backward and forwards. eg 13 is an emrip number because 13 and its reversed word 31 is also a prime number.*/


import java.util.*;					//calling util package
class emripnumber
{
	public static void main(String arg[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int num=sc.nextInt();
		int num_copy=num;
		int c1=0,c2=0;				//variables to store the count of factors
		int i,sum=0,d=0;			//variables to find the reverse of the number
	
		for(i=1;i<=num;i++)			//to find the number of factors of the number
		{
 		 if(num%i==0)
		 c1++;
		}

 	  	if(c1==2)	
    		{					//loop to find the reverse of the number if the number is a prime
			do		
	    		{
	      		  d=num%10;
	      		  sum=sum*10+d;
	      		  num=num/10;
	      		  }while(num!=0);
	
			for(i=1;i<sum;i++)
			{
	  			if((sum%i)==0)
				c2++;
			}

			if(c2==1)			//to check if the reversed number is a prime number
			System.out.println(num_copy+" is an emrip number");

			else
			System.out.println(num_copy+" is not emirp no");
		}
	
			else
			System.out.println(num_copy+" is not emirp no");
   		

	}						//end of main function
}							//end of class




