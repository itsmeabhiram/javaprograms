/*Design a class to represent a bank account.
    data members: name of depositer
	              type of account
	              account number
	              balance amount
    Method: To assign initial values
                     To deposit amount
	   To withdraw the amount after checking the balance(minimum balance should be 1000)
   	  To display the name and the balance*/



import java.util.*;
class bank
{
String name;
String type;
int acno;
double bal;
int amt;
int wamt;

bank()
{
name="";
type="";
acno=0;
bal=0.0;
}

void deposit()
{
Scanner sc=new Scanner(System.in);
System.out.println("ENTER AMOUNT TO BE DEPOSITED");
amt=sc.nextInt();
bal=bal+amt;
}


void withdraw()
{
Scanner sc=new Scanner(System.in);
System.out.println("ENTER AMOUNT TO BE WITHDRAWN");
wamt=sc.nextInt();
if(bal-wamt>1000)
{
bal=bal-wamt;
}
else
{
System.out.println("TRANSACTION NOT POSSIBLE AS MINIMUM BALANCE IS LESS THAN 1000");
}
}
void display()
{
System.out.println(name);
System.out.println("BALANCE AMOUNT IS-"+bal);
}

public static void main(String arg[])
{
Scanner sc=new Scanner(System.in);

bank ob=new bank();
ob.name=sc.next();
ob.bal=sc.nextInt();
ob.deposit();
ob.withdraw();
ob.display();
}
}
