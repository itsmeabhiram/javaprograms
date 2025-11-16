import java.util.*;
class kaztro
{
public static void main(String arg[])
{
Scanner sc=new Scanner(System.in);
String a=sc.next();
char i,j,k;
i = a.charAt(0);
j = a.charAt(1);
k = a.charAt(2);

System.out.println("   "+i+"   "+j+"   "+j+"   "+i);
System.out.println("   "+k+"   "+i+"   "+i+"   "+k);
System.out.println("   "+k+"   "+i+"   "+i+"   "+k);
System.out.println("   "+i+"   "+j+"   "+j+"   "+i);
}

}