//Program to illustrate inheritance

import java.util.*;		            //invoking the util package

class student 
{
int rollno;
String Name;
String Address;

void Input()  			             //function to input the data
   {
     Scanner ob=new Scanner(System.in);
System.out.println("RollNo:");    
 rollno=ob.nextInt();
System.out.println("Name:");      
Name=ob.next();
System.out.println("Address:");      
Address=ob.next();
   }
  void Display()			              //function to display the data
  {
    System.out.println("RollNo:- "+rollno);
    System.out.println("Name:- "+Name);
    System.out.println("Address:- "+Address);
     
}
}
class Marklist2 extends student		//sub class for Student
  {
 int Mark1,Mark2,Mark3;
int Total=0;
int Average=0;
void Accept()						//function to input the data
{
Scanner ob=new Scanner(System.in);		//scanner class
System.out.println("Enter the marks");
Mark1=ob.nextInt();
Mark2=ob.nextInt();
Mark3=ob.nextInt();
}
void Calculate()						//function to calculate the total and averag
{
Total=Mark1+Mark2+Mark3;
 Average=Total/3;
}


void Output()
{
System.out.println("Total:-"+Total);
System.out.println("Average:-"+Average);
}

}
class Admission1 extends Marklist2	 //sub class for Marklist2
{
int Amd;
void Cal()
{
super.Calculate();
if(Average==100)
{
Amd=1;
}
else if(Average>=80)
{
Amd=2;
}
else if(Average>=60)
{
Amd=3;
}
else
{
Amd=0;
}
}
void Out()
{
if(Amd==1)
{
System.out.println("Professional Course");
}
else if(Amd==2)
{
System.out.println("Engineering");
}
else if(Amd==3)
{
System.out.println("Degree Course");
}
else
{
System.out.println("No Admission");
}
}
public static void main(String ar[])			//main()function
{
Admission1 Asn=new Admission1();
Asn.Input();
Asn.Accept();
Asn.Calculate();
Asn.Cal();
Asn.Display();
Asn.Output();
Asn.Out();
}						//main ()function ends

}						//class ends
