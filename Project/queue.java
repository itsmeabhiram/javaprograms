/*Queue is a linear data structure which enables the user to add integers from rear end and remove integers from the front end,using FIFO(First In First Out)principle.Define a class Queue with the following details:
                                        Class name:Queue

Data members/instance variable : 
                                                 arr[]:integer array to hold maximum 50 elements.
                                                   cap:integer to store the maximum size of the array/queue.
                                                 front:integer to point to the index of front end.
                                                  rear:integer to point to the index of rear end.

         Member function/methods:
                                   Queue(int x):constructor to initialize cap=nx,front=0,rear=-1.
                       void Push():to push or insert  number at the rear location,if possible,                                                                          otherwise display a message"QUEUE OVERFLOWS".
                                      void Pop():to pop an integer from the front of queue,if possible,                                                                                              otherwise display a message"QUEUE UNDERFLOWS".
                                    void show():to print  the elements present in the queue,if possible,                                                                                           otherwise display a message"QUEUE UNDERFLOWS".

Specify the class Queue giving details of the constructor the functions void Push(int),void Pop()and void show().Write a main()function to an create object and call the functions accordingly to enable the task.*/

import java.util.*;//invoking the util package
class queue
{
static int arr[]=new int[5];//integer array that will perform queue operations 

static int cap,front,rear;//Declaring the variables
public static void main(String ar[])//main()function begins
{
Scanner Sc=new Scanner(System.in);//invoking scanner class
System.out.println("ENTER THE SIZE OF THE ARRAY");
int s=Sc.nextInt();//inputing the size of the array
queue obj=new queue(s); //creation of  object of class that passes s to nx as size
int ch;
do//begining of  do-while loop
{
System.out.println("1:PUSH");
System.out.println("2:POP");
System.out.println("3:SHOW");
System.out.println("4:EXIT");
System.out.println("ENTER THE CHOICE");
 ch=Sc.nextInt();//inputing your choice
switch(ch)
{
case 1:obj.Push();//calling the function for inserting the element
              break;  
case 2:obj.Pop();//calling the function for deleting the element
              break;  
case 3:obj.show();//calling the function for printing the elements of the array
              break; 
case 4:System.out.println("Exit");
               break;
default: System.out.println("Invalid");
               break;
}
}while(ch!=4);//end of do-while loop
}//main() function ends

queue(int nx) //parameterized constructor 
{
cap=nx;
front=0;
rear=-1;
}
void Push() //function to perform PUSH operation
{
Scanner Sc=new Scanner(System.in);//creating scanner class
if(rear==cap)//to check whether the queue has any empty spaces
{
System.out.println("QUEUE OVERFLOWS");
}
else
{
rear++;
System.out.println("ENTER THE NUMBER TO BE INSERTED");
int num=Sc.nextInt();//inputing the element to be inserted
arr[rear]=num;
}
}
void Pop() //function to perform POP operation
{
if(rear==-1)//to check whether queue has any elements
{
System.out.println("QUEUE UNDERFLOWS");
}
else
{ 
int temp=arr[front];//deleting the element
front++;
System.out.println("The deleted element is ="+temp);//printing the deleted element
}
}
void show() //function to print the  elements of the queue/array
{
for(int i=front;i<=rear;i++)
{
System.out.println(" ");
System.out.println(arr[i]+ "\t");//printing the array element
}
}
}// end class
