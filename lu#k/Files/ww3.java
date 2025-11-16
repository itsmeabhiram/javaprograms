import java.util.*;
import java.io.*;
class ww3
{
public static void main(String ar[])throws IOException
{
Scanner sc=new Scanner(System.in);
String name=sc.next();
System.out.println("Please Type The File Extention that u want to convert");
String ext = sc.next();
FileReader fr=new FileReader(name+".txt");
BufferedReader br=new BufferedReader(fr);

FileOutputStream fo=new FileOutputStream(name+"."+ext);
DataOutputStream Do=new DataOutputStream(fo);

while(br.readLine()!=null)
{
Do.writeChars(br.readLine());
}


br.close();
fr.close();
Do.close();
fo.close();
}
}
