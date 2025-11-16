//PROGRAM TO GENERATE THE COMPOSITE-MAGIC NUMBER
import java.util.*;				//to invoke the util package
class Compmagic
{
public static void main(String ar[])	//main()function 
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter the lower limit");
int min=sc.nextInt();
System.out.println("Enter the upper limit");
int max=sc.nextInt();
int i,c1;
c1=0;

System.out.println("THE COMPOSITE MAGIC INTEGERS ARE:");
for(i=min;i<=max;i++)
{
boolean da=compo(i);
boolean ma=magic(i);
if(da&&ma)
{

System.out.println(i);
c1++;
}
}
System.out.println("FREQUENCY  OF THE COMPOSITE MAGIC INTEGER IS:"+c1);
}							//main()function ends
public static  boolean compo(int n)      //function to check number is a composite number
{
int i;
int c=0;
for(i=1;i<=n;i++)
{

if(n%i==0)
{
c++;
}}
if(c>2)
{
return (true);
}							//if ends
else
{
return(false);
}							//else ends
}

public static boolean magic(int n)    //function to check number is a  magic number
{
int i;
int r;
int s=0;

do
{
s=0;
do
{
r=n%10;
s=s+r;
n=n/10;
}while(n>0);					//inner do while ends
n=s;
}while(s>9);					//outer do while ends

if(s==1)
{
return(true);
}			//if ends
else
{
return(false);
}			//else ends
}			//function ends

}			//class ends
