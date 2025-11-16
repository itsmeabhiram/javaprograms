import java.util.*;
class uni
{
public static void main(String arg[])
{
Scanner sc=new Scanner(System.in);
int m,n,a,b;
System.out.println("ENTER THE RANGE with smaller value first");
m=sc.nextInt();
n=sc.nextInt();
for(int i=m;i<=n;i++)
{
a=i;
b=uniq(a);
if(b==1)
System.out.print(a+" ");

}


}


public static int uniq(int n)
{
String s=Integer.toString(n);
String s2=" ";
char ch;
int l,f=0;
for(int i=0;i<s.length();i++)
{
	ch=s.charAt(i);
	l=s.lastIndexOf(ch);
		 if(l!=i)
		 {
		  f=1;
		  break;	
		  }
		  
}


int m=Integer.valueOf(s);
if(f==1)
return(0);
else
return(1);
}


  }
