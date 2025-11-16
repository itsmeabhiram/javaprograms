import java.util.*;
import java.io.*;

class reader
{
public static void main(String arg[])throws IOException
{
Scanner sc = new Scanner(System.in);
FileReader fw=new FileReader("hell.txt");
BufferedReader bw=new BufferedRaeder(fw);

System.out.println(bw.nextLine);
System.out.println(bw.nextLine);
pw.close();
bw.close();
fw.close();
}
}