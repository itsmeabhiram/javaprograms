/*Design a class to represent a bank account.
    data members:     name of depositer
	              type of account
	              account number
	              balance amount
    Method: bank(): 		Constructor to assign initial values
            void deposit():     To deposit amount
	    void withdraw():    To withdraw the amount after checking the balance(minimum balance should be 1000)
   	    void display():     To display the name and the balance*/



import java.util.*;	//calling util package
class bank
{

String name;
String type;
int acc_num;
double bal;
int amt;
int withdrawn_amt;

	bank()		//constructor to initialise values
	{
	name="";
	type="";
	acc_num=0;
	bal=0.0;
	}


	void deposit()		// To deposit amount
	{
	Scanner sc=new Scanner(System.in);
	System.out.println("ENTER AMOUNT TO BE DEPOSITED");
	amt=sc.nextInt();
	bal=bal+amt;
	}


	void withdraw()		//To withdraw the amount after checking the balance
	{	
	Scanner sc=new Scanner(System.in);
	System.out.println("ENTER AMOUNT TO BE WITHDRAWN");
	withdrawn_amt=sc.nextInt();

		if(bal-withdrawn_amt>1000)		//checks if the balance after withdrawal is more than minimum balance
		{
		bal=bal-withdrawn_amt;
		}

		else
		{
		System.out.println("TRANSACTION NOT POSSIBLE AS MINIMUM BALANCE IS LESS THAN 1000");
		}
	}


	void display()		//To display the name and the balance
	{
	System.out.println(name);
	System.out.println("BALANCE AMOUNT IS- "+bal);
	}


	public static void main(String arg[])
	{
	Scanner sc=new Scanner(System.in);

	bank ob=new bank();		//creating the object of the class
	System.out.println("ENTER NAME");
	ob.name=sc.next();		//calling the function name
	System.out.println("ENTER BALANCE");
	ob.bal=sc.nextInt();		//calling the function bal
	ob.deposit();			//calling the function deposit
	ob.withdraw();			//calling the function withdraw
	ob.display();			//calling the function display
	}				//end of main function
}					//end of class
