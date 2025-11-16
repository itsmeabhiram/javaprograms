/*THE CONSECUTIVE PRIME NUMBERS ARE KNOWN AS PRIME TRIPLETS IF THEY SATISFY THE FOLLOWING CONDITION:(n,n+2,n+6)ARE ALL PRIME OR  (n,n+4,n+6) ARE ALL PRIME. WHERE n is a integer number greater than 0. IF n=5 THEN 5,5+2=7,5+6=11. HERE 5,7,11 ARE ALL PRIMES SO (5,7,11) ARE PRIME TRIPLETS. IF n=7 THEN 7,7+2=9,7+6=13. HERE 7,9,13 ALL ARE NOT PRIMES SO (7,9,13) ARE NOT PRIME TRIPLETS.
BUT IF n=7 THEN 7,7+4=11,7+6=13.HERE (7,11,13) ARE ALL PRIMES.SO 7,11,13 ARE THE PRIME TRIPLETS.*/

import java.util.*;
class primetrip
{
	static boolean prime(int n)
	{
	int i;
	int f=0;
		for(i=2;i<n;i++)	//to check if the number is prime
		{
			if(n%i==0)	
			{
			f=1;
			break;
			}
		}

	if(f==0)
	return (true);
	
	else
	return (false);
	}

	public static void main(String arg[])
	{
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the number ");
	int n=sc.nextInt();

	boolean b1,b2,b3,b4;	//to find the next prime numbers acording to the condition
	b1=prime(n);
	b2=prime(n+2);
	b3=prime(n+4);
	b4=prime(n+6);

	if(b1 && b2 &&b4)
	System.out.println(n+","+(n+2) +","+(n+6) +"are prime triplets");

	else if(b1&&b3&&b4)
	System.out.println(n +"," +(n+4) +","+ (n+6)+"are prime triplets");

	else
	System.out.println("Not prime triplets");

}
}





