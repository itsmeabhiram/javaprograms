import java.util.*;
import java.io.*;

class asa
{
public static void main(String arg[]) throws IOException
{
Scanner sc=new Scanner(System.in);
FileWriter fw=new FileWriter("mai.txt");
BufferedWriter bw=new BufferedWriter(fw);
PrintWriter pw=new PrintWriter(bw);

String name[]= new String[2];
String rollno[] = new String[2];
String mark[] = new String[2];
int i;

for(i = 0;i<=1;i++)
{
name[i] = sc.nextLine();
rollno[i] = sc.nextLine();
mark[i] = sc.nextLine();
}



pw.println("        Name          Rollno        Mark ");

for(i = 0;i<=1;i++)
{
pw.print(name[i]);
pw.print("    "+rollno[i]+"     ");
pw.println(mark[i]);
}    



pw.close();
bw.close();
fw.close();

}
}

