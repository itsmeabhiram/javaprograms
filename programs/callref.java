//PROGRAM  TO ILLUSTRATE CALL BY REFERENCE

class callref				  
{
int f=3;
int g=5;
public static void main(String ar[])  //main function
{
callref obj=new callref();                     //creating object
System.out.println(" Before Call By Value"); //printing before call by value
System.out.println(obj.f);
System.out.println(obj.g);
swap(obj.f,obj.g);                         //calling the function for call by value
System.out.println(" After Call By Value");//printing after call by value
System.out.println(obj.f);
System.out.println(obj.g);


System.out.println(" Before Call By Reference");//printing before call by reference
System.out.println(obj.f);
System.out.println(obj.g);
swap(obj);                              //calling the function for call by reference
System.out.println(" After Call By Reference");//printing after call by reference
System.out.println(obj.f);
System.out.println(obj.g);
}
public static void swap(int a,int b)
{
int temp;                            //Exchanging the values
temp=a;
a=b;
b=temp;
}
public static void swap(callref  ob)
{
int temp;                               //Exchanging the values
temp=ob.f;
ob.f=ob.g;
ob.g=temp;
}
}					//end of class
