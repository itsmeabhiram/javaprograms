import java.util.*;
import java.io.*;

class lel
{
public static void main(String arg[])throws IOException
{
Scanner sc = new Scanner(System.in);
String mwone = sc.next();
FileWriter fw=new FileWriter(mwone);
BufferedWriter bw=new BufferedWriter(fw);
PrintWriter pw = new PrintWriter(bw);

pw.println(sc.nextLine());
pw.println(sc.nextLine());
pw.println(sc.nextLine());
pw.println(sc.nextLine());
pw.println();
pw.close();
bw.close();
fw.close();
}
}

