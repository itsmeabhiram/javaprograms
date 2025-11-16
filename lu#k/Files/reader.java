import java.util.*;
import java.io.*;

class reader
{
public static void main(String arg[])throws IOException
{
Scanner sc = new Scanner(System.in);
FileReader fr=new FileReader("hell.txt");
BufferedReader br=new BufferedReader(fr);
String s=br.readLine();
System.out.println(s);
br.close();
fr.close();
}
}