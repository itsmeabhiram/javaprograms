import java.util.*;
class magicsymbol
{
public static void main(String ar[])
{
Scanner sc=new Scanner(System.in);
int i,value=1;
char c[]=new char[18];

c[0]=(char)1;
c[1]=(char)2;
c[2]=(char)3;
c[3]=(char)4;
c[4]=(char)5;
c[5]=(char)6;
c[6]=(char)11;
c[7]=(char)12;
c[8]=(char)15;
c[9]=(char)14;
c[10]=(char)16;
c[11]=(char)17;
c[12]=(char)18;
c[13]=(char)19;
c[14]=(char)20;
c[15]=(char)21;
c[16]=(char)23;
c[17]=(char)35;


char ch,ch2;
ch=c[(int)(Math.random()*17)];


for(i=0;i<100;i++)
{
System.out.print(i+"\t");
if(i%9==0)
System.out.println(ch);
else
{
do
{
ch2=c[(int)(Math.random()*17)];
}while(ch2==ch);
System.out.println(ch2);
}
}

int ch3=sc.nextInt();
System.out.print("\n"+"\n"+"\t"+"************"+"\n"+"*"+"\t"+"\t"+ch+"\t"+"\t"+"*"+"\n"+"\t"+"************");
}
}
