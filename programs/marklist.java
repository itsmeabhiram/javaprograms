import java.util.*;
class marklist
{
  int ID;
  String Name,Address;
 int Mark1,Mark2,Mark3;
int Total;
int Average;



  void Input()
   {
     Scanner ob=new Scanner(System.in);
     System.out.println("ENTER THE ID NUMBER");
     ID=ob.nextInt();
     System.out.println("ENTER THE NAME");
      Name=ob.next();
     System.out.println("ENTER THE ADDRESS");
      Address=ob.next();
   }
  void Display()
  {
    System.out.println("ID:-"+ID);
    System.out.println("Name:-"+Name);
    System.out.println("Address:-"+Address);
  }


public static void main(String arg[])
{
marklist sda=new marklist();
sda.Input();
sda.Accept();
sda.Calculate();
sda.Display();
sda.Output();
}
void Accept()
{
Scanner ob=new Scanner(System.in);
System.out.println("ENTER THREE MARKS");
Mark1=ob.nextInt();
Mark2=ob.nextInt();
Mark3=ob.nextInt();
}
void Calculate()
{
Total=Mark1+Mark2+Mark3;
Average=((Total)/3);
}
void Output()
{
System.out.println("Total:-"+Total);
System.out.println("Average:-"+Average);
}
}

