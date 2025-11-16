
import java.util.*;
class days
{
static int n[]={31,28,31,30,31,30,31,31,30,31,30,31};
static String mn[]={"January","February","March","April","May","June","July","August","September","October","November","December"};
static int yr;
public static void main(String arg[])
{
Scanner sc=new Scanner(System.in);
yr=sc.nextInt();
int flag=0;
if(yr%4==0||yr%400==0)
{flag=1;
n[1]=29;
}
int no=sc.nextInt();
check(no);
int no1=sc.nextInt();
int tot;
int no2;
if(flag==1)
tot=366;
else tot=365;
if(no+no1>tot)
{no2=(no+no1)-tot;
yr++;
}
else
no2=no+no1;
check(no2);
}
public static void check(int no)
{ 



String mn[]={"January","February","March","April","May","June","July","August","September","October","November","December"};

int i=0;
while(no>n[i])
{no=no-n[i];
i++;
}
System.out.println(no+","+mn[i]+","+yr);
}

}
