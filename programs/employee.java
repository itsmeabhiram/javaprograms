import java.util.*;//invoking the util package
class Employee// definition of base class
{
int empc;//variable for storing employee code
double Bpay;//variable for storing basic salary
Employee()//non-parameterised constructor for class OverTime
{
int empc=0;
}
Employee(int c,double p)//parameterised constructor for class OverTime
{
super();//to inherit the non-parameterised constructor Employee
empc=c;
Bpay=p;
}
public void Display()//function to display the employee code and basic salary

{
System.out.println("THE EMPLOYEE CODE: "+empc);//printing the employee code
System.out.println("the basic salary is "+Bpay);//printing the basic salary
}
}//closing the base class                                                                                                                                                                                   
class OverTime extends Employee//creating a subclass
{
int Nd;
float Rate;
double gsalary;
float extra;
OverTime(int n,float r)//parameterised constructor for class OverTime
{
super(254,5000.0);// to invoke parameterised constructor of class Employee
Nd=n;Rate=r;
}
public double Calculate() //function to calculate salary for extra hours and net salary
{
extra=Nd*Rate;//calculating salary for extra hours
gsalary=Bpay+extra;//calculating net salary
System.out.println("The Amount Paid For Extra Hours Is:"+extra);//printing the salary for extra hours
System.out.println("The Net Salary Is "+gsalary);//printing the net salary
return(gsalary);//returning the net salary 
}
public void Show()// displaying the salary for extra hours and net salary
{
System.out.println("The Amount Paid For Extra Hours Is:"+extra);
System.out.println("The Net Salary Is "+gsalary);
}
public static void main(String ar[])//main()function
{
OverTime obj=new OverTime(5,500.50f);//creating the object for class OverTime
obj.Calculate();//calling function Calculate() 
obj.Display();//calling the function Display()
obj.Show();//calling the function Show()
}//closing the main() function
}//closing the subclass
