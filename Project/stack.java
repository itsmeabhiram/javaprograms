/*Stack is a linear data structure which enables the user to add and  remove integers from the one end,  using  the concept LIFO(Last In First Out).Define a class Stack with the following details:
                                 Class name	: 	Stack
                           Data   members	: 
                                         stk[ ]	: 	integer array to hold  
                                                       		 maximum 50 elements.
                                        cap 	 :	 integer to store the maximum 
                                                       		 size of the array/stack.
                                           top 	 : 	integer to point to the index of 
                                                       		 the topmost element of the stack.
                        Member function	 :
                   Stack (int nn)	 :	 parameterized constructor to  
initialize   cap =nn and top=-1.
                  void  Push(int num)		 : 	to push or insert argument number at     
                                                                        the  top  location, if possible,    
                                           			otherwise display a message 
"STACK  OVERFLOWS".
void  Pop()         :          to pop or remove an 
                                      integer from the top of the                                               
                                     stack, if possible, otherwise 
                                     display a message 
"STACK  UNDERFLOWS".
                             void  display() 	 :	to print  the elements present in the 
stack, if possible, otherwise
 display a message
 "STACK UNDERFLOWS".

Specify the class Stack giving details of the constructor the functions void Push(int),void Pop()and  void display().Write a main()function to an create object and call the functions accordingly to enable the task.

*/

import java.util.*;			//invoking the util package
class stack
{
static int stk[]=new int[5];	//integer array that will perform stack operations 
				//Declaring the variables
static int cap,top;
public static void main(String ar[])	// main() function begins
{
Scanner sc=new Scanner(System.in); // invoking scanner class
System.out.println("ENTER THE SIZE OF THE ARRAY");
int size=sc.nextInt();
stack obj=new stack(size); 		//creation of  object of class that passes s to nx as size
int ch;
do						//begining of  do-while loop
{
System.out.println("1:PUSH");
System.out.println("2:POP");
System.out.println("3:DISPLAY");
System.out.println("4:EXIT");
System.out.println("ENTER THE CHOICE");
ch=sc.nextInt();		//inputing your choice
switch(ch)
{
case 1:obj.Push();		//calling the function for inserting the element
              break;  
case 2:obj.Pop();		//calling the function for deleting the element
              break;  
case 3:obj.display();	//calling the function for printing the elements of the                  
                                           //array
              break; 
case 4:System.out.println("Exit");
               break;
default: System.out.println("Invalid");
               break;
}
}while(ch!=4);
}			//main () function ends
stack(int nn)		 //parameterized constructor 
{
cap=nn;
top=-1;
}
public  void Push()				 //function to perform PUSH operation
{
Scanner sc=new Scanner(System.in);//invoking scanner class
if(top==cap)				        //to check whether the queue has any empty  
                                                                    //spaces
{
System.out.println("STACK OVERFLOWS");
}
else
{
top++;
System.out.println("ENTER THE NUMBER TO BE INSERTED");
int num=sc.nextInt();			//inputing the element to be inserted
stk[top]=num;
}
}
public void Pop()				 //function to perform POPoperation
{
if(top<=0)
{
System.out.println("STACK  UNDERFLOWS");
}
else
{ 
top--;
int temp=stk[top];
stk[top]=0;
System.out.println("The deleted element is ="+temp);
}
}
public void display()		 //function to print the  elements of the 
                                                            // stack/array
{

for(int i=top;i>=0;i--)
{
System.out.println(stk[i]);
}
}

}                                                         



