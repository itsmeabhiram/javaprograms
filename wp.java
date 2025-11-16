import java.util.*;
class wp
{
	public static void main(String arg[])
	{
		Scanner sc = new Scanner(System.in);
		int m,n;
		System.out.println("Please Enter the Values of m & n");
		m = sc.nextInt();
		n = sc.nextInt();
		if(m<n && m>=99 && m<=10000 && n>=99 && n<=10000)
		{
			long no1,no2,no3,finalno1,finalno2,finalno3 = 0;
			long finl,finaltemp,p = 0;
			int flag1= 0,flag2= 0,flag3= 0,flag4= 0,flag5= 0,flag6= 0,flag7= 0,flag8= 0,flag9 = 0;
			int freq= 0,i= 0;
		    long A[] = new long[100];
			A[0] = 0;
			int d1 = 0 ,d2 = 0,d3 = 0;
			for(no1=m;no1<=n;no1++)
			{
				no2 = no1 * 2;
				no3 = no1 * 3;
				
				finalno1 = no1;
				finalno2 = no2;
				finalno3 = no3;
				
				do
				{
					d1++;
					finalno1 = finalno1/10;
				}while(finalno1!=0);
					
				do
				{
					d2++;
					finalno2 = finalno2/10;
				}while(finalno2!=0);
					
				do
				{
					d3++;
					finalno3 = finalno3/10;
				}while(finalno3!=0);
					
				
				finl = no1*(int)Math.pow(10,(d2+d3)) + no2*(int)Math.pow(10,d3) + no3;
				finaltemp = finl;
				
				for(int a = 1; a<= (d1+d2+d3) ; a++)
				{
					
					p = finaltemp%10;
					finaltemp = finaltemp/10;
					
					if(p==1)
						 flag1++;
					 
					 if(p==2)
						 flag2++;
					 
					 if(p==3)
						 flag3++;
					 
					 if(p==4)
						 flag4++;
					 
					 if(p==5)
						 flag5++;
					 
					 if(p==6)
						 flag6++;
					 
					 if(p==7)
						 flag7++;
					 
					 if(p==8)
						 flag8++;
					 
					 if(p==9)
						 flag9++;
					 
					 
					 
				}	 
				
				if(flag1==1 && flag2==1 && flag3==1 && flag4==1 && flag5==1 && flag6==1 && flag7==1 && flag8==1 && flag9==1)
				{
					freq++;
					A[i]=no1;
					i++;
				}
				flag1= 0;flag2= 0;flag3= 0;flag4= 0;flag5= 0;flag6= 0;flag7= 0;flag8= 0;flag9 = 0;
				d1 = 0 ;d2 = 0;d3 = 0;
			}
			System.out.println();
			System.out.println();
			System.out.println("THE FASCINATED NUMBERS ARE:");
			if(A[0] == 0)
			{
				System.out.print("NIL");
			}	
			for(int j = 0; j< i;j++)
			{
				System.out.print(A[j]+"\t");
			}
			
			System.out.println();
			System.out.println();
			System.out.println();
			System.out.println("FREQUENCY OF FASCINATED NUMBERS:"+freq);
		}
		 else
        {
            System.out.println("INVALID INPUT");
        }
    }
}