import java.util.*;
class project10
{
static int ar[]=new int[10];
static int front=-1;
static int rear=-1;
public static void main(String ar[])
{
Scanner sc=new Scanner(System.in);
do
{
System.out.println("1.Enqueue");
System.out.println("2.Dequeue");
System.out.println("3.Traverse");
System.out.println("4.Quit");
System.out.println("Enter the choice");
int choice =sc.nextInt();

switch(choice)
{
case 1:enqueue();
          break;
case 2:dequeue();
          break;
case 3:traverse();
         break;
case 4:System.out.println("the program is going to end");
          break;
}
}while(choice!=4);
}

public static void enqueue()
{
Scanner sc=new Scanner(System.in);
if(front==-1)
{
front=0;
rear=0;
ar[rear]=sc.nextInt();
System.out.println(ar[rear]+"is enqueued");
}
else if(rear==ar.length-1)
System.out.println("Overflow");

else
{
rear++;
ar[rear]=sc.nextInt();
System.out.println(ar[rear]+"is enqueued");
}
}

public static void dequeue()
{
if(front==-1)
System.out.println("Underflow");

else if(front==rear)
{
System.out.println(ar[front]+"is going to be dequeued");
ar[front]=0;
front=-1;
rear=-1;
}

else
{
System.out.println(ar[front]+"is going to be dequeued");
ar[front]=0;
++front;
}
}

public static void traverse()
{
for(int i=front;i<=rear;i++)
System.out.println(ar[i]);
}
}
