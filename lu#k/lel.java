import java.util.*;
import java.io.*;

class lel
{
public static void main(String arg[])throws IOException
{
Scanner sc = new Scanner(System.in);
FileWriter fw=new FileWriter("hell.txt",true);
BufferedWriter bw=new BufferedWriter(fw);
PrintWriter pw = new PrintWriter(bw);

pw.print(sc.nextLine());

fw.close();
bw.close();
pw.close();
}
}

