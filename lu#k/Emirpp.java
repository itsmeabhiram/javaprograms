/*An emirp number is a number which is prime backwards and forwards.Write a program to check 
whether a number is emirp or not*/
import java.util.Scanner;
 public class Emirpp
  {
 public static void main(String args[])
  {
 Scanner kb=new Scanner(System.in);
System.out.println("Enter a number");
  int n=kb.nextInt(); 
 int count=0,digit,reverse=0,count2=0;
for(int i=1;i<=n;i++)
{
 if(n%i==0)
count++;
   }
  if(count==2) 
  {
while(n!=0)
{
 digit=n%10;
reverse=reverse*10+digit;
n=n/10;
 }
 }
for(int i=1;i<=reverse;i++) 
  {
if(reverse%i==0)
 {
count2++;
   }
  }
if(count2==2)//check a number is emirp or not
System.out.println(n+"is an emirp number");
else
System.out.println(n+"is not an emirp number");
}
}