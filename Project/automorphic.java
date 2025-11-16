/*An automorphic integer is a positive integer(without leading zeroes) which is present on the right side in the square of that integer.
E.G.n=5
n*n=5*5=25. In 25 the right dgit is 5. Therefore the number is automorphic. 7*7=49,but it is not ending with 7,therefore it is not an automorphic number.
Given two positive integers m and n where m<=2000 and n<=2000 and m<n. Write a program to determine and display the automorphic integers from the range m and n(both inclusive)along with the count in the following format.
Sample output:
case 1 when m=20 and n=2000
THE AUTOMORPHIC NUMBERS ARE-25,76,376,625
THE FREQUENCY OF AUTOMORPHIC NUMBERS ARE- 4
case 2 when m=100 and n=3000
output OUT OF RANGE*/


import java.util.*;				//calling util package
class automorphic
{
public static void main(String arg[])
{
Scanner sc=new Scanner(System.in);
System.out.println("ENTER THE VALUES OF m AND n");
int m=sc.nextInt();
int n=sc.nextInt();
int count=0;					
int i,d1,d2,quotient,no;			//variables to execute loops and to store the values of the number and its squares
int f;						
	
if(m<=2000 && n<=2000 && m<n)
	{
 System.out.print("THE AUTOMORPHIC NUMBERS ARE- ");
   for(i=m;i<=n;i++)				//find the numbers in the range m to n
    {
     quotient=i*i;
     no=i;
     f=0;		
                do				//find the right most digit of the number and its square
                {
		d1=quotient%10;
		d2=no%10;			
	 			if(d1!=d2)	
	 			{
	 			f=1;
	 			break;
	 			}
				else
				{
 			 	no=no/10;	
 		 		quotient=quotient/10;
 		 		}
		}while(no!=0);
	if(f==0) 				//check if automorphic and to display it
 	{
 	System.out.print(i+",");
 	count++;
 	}
   }
System.out.println("\n"+"FREQUENCY OF AUTOMORPHIC NUMBERS ARE- "+count);
}

else
System.out.println("OUT OF RANGE");
}					        //end of main function
}						//end of class