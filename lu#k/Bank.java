import java.util.*;
public class Bank
{
String name,type;
int acno,amt1;
double amt;
static double bal;
public void initial()
{
name="  ";
type=" ";
acno=0;
amt=0.0;
}
Scanner kb=new Scanner(System.in);
public  void dep()
{
System.out.println("enter name");
name=kb.nextLine();
System.out.println("enter ac type");
type=kb.nextLine();
System.out.println("enter ac no");
acno=kb.nextInt();
System.out.println("enter amt");
 amt=kb.nextDouble();
bal=bal+amt;
}
public void withdraw()
{
if(bal>1000)
{
System.out.println("enter amt to be withdrawed");
amt1=kb.nextInt();
amt=bal-amt1;
}
else
System.out.println("the amt is not sufficient enough to withdraw");
}
public void display()
{
System.out.println("the name is"+name);
System.out.println("the balance amt is"+amt);
}

public static void main(String args[])
{
Bank o1=new Bank();
o1.initial();
o1.dep();
o1.withdraw();
o1.display();
}
}




