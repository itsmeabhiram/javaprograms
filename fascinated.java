import java.util.*;
class fascinated
{
    public static void main(String ar[])
    {
        Scanner sc=new Scanner(System.in);
        int m,n;
        System.out.print("m=");
        m=sc.nextInt();
        System.out.println();
        System.out.print("n=");
        n=sc.nextInt();
        int no,no1,no2;
        String s="";
        int f=0;
        int count=0;
        if(m>=99&&n<=10000&&m<n)
        {
            System.out.println("THE FASCINATED NUMBERS ARE:");
            for(no=m;no<=n;no++)
            {
                no1=no*2;
                no2=no*3;
                s=""+no+no1+no2;

            char ch,ch1;
            for(ch='1';ch<='9';ch++)
            {
                f=0;
            for(int i=0;i<s.length();i++)
            {
                ch1=s.charAt(i);
                if(ch==ch1)
                {
                    f++;
                }


            }
            if(f!=1)
                break;
            }
            if(f==1)
            {
                count++;
                System.out.print(no+"\t");
            }
            }
                if(count==0)
            {
            System.out.println("NIL");
            System.out.println("FREQUENCY OF FASCINATED NUMBERS:"+count);
            }
            else
                System.out.println("FREQUENCY OF FASCINATED NUMBERS:"+count);
        }
        else
        {
            System.out.println("INVALID INPUT");
        }
    }
}
