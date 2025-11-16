/* A class number has been defined to find the factorial of a number and another class series has been defined to find the sum of factorial

class name : number
Data members 
 
int n - integer to store the number
int f - integer to store the factorial

Member Functions

number(int nn) - parameterised constuctor
int factorial(int a)- parameterised constructor to find the factorial
void display1()- function to display details


class Name  :  series101

Data Members

int sum- integer to store sum of factorials

Member variables

series101(int k,int z) - parameterised constructor
void calsum() - function to calculate the sum
void display() - function to display details

a) Specify the class number giving details of the function
factorial() and display1()
b)Specify the class series101 giving details of the function calsum() and display()
*/

import java.util.*;//invoking util package
class number1//base class
{
//member variables
int n;
int f=1;

public static void main(String ar[])
{
Scanner sc=new Scanner(System.in);//Scanner object
System.out.println("enter the number");
int num=sc.nextInt();//entering the number 
series101 obj= new series101(0,num);//object creation
//calling all functions
obj.calsum();
obj.display1();
obj.display();
}

number1(int nn)//parameterised constructor
{
n=nn;
}
int factorial(int a)//function to find the factorial
{
int i;//loop variable
f=1;//setting the initial value of factorial as 1 
for(i=1;i<=a;i++)
{
f=f*i;//calculating factorial
}
return(f);//returning the value of factorial
}
void display1()//function to display the deatails
{
//printing the details
System.out.println("Number=" + n);
System.out.println("Factorial="+ f);
}
}


class series101 extends number1//derived class
{
int sum;//member variable
series101(int k,int z)//parameterised constuctor
{
super(z);//invoking the constuctor of the base class
sum=k;//setting inital value of construtor
}
void calsum()//function to calculate the sum
{
int i;//loop variable
sum=0;//initial value of sum is set as 0
for(i=1;i<=n;i++)
{
sum=sum+super.factorial(i);//finding sum
}
}
void display()//function to display the details 
{
System.out.println("Sum=" + sum);//printing the sum
}


}

