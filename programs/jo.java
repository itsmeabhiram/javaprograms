import java.io.IOException;
import java.util.*;
import javax.swing.*;
import java.awt.*;
class jo
{

static char a1=' ';
static char a2=' ';
static char a3=' ';
static char a4=' ';
static char a5=' ';
static char a6=' ';
static char a7=' ';
static char a8=' ';
static char a9=' ';
public static void main(String arg[])
{
Scanner sc = new Scanner(System.in);
cls();
 System.out.println("#############################################################################");
 System.out.println("##[         --- Welcome to tictactoe ---          ]############ /*\\##########");
 System.out.println("##[    A Game Created By Rocking Students of      ]########  _-`*** , #######");
 System.out.println("##[        XII B(Computer Science Batch)          ]#####  _-*       )  ######");
 System.out.println("##[  Special Thanks To Savitha & Priya Teachers   ]### _-*          |  ######");
 System.out.println("################################################### _-*            :  #######");
 System.out.println("######################################### __---___-*              |  ########");
 System.out.println("######################################  _*   ,,                  :  `,,  ####");
 System.out.println("#################################### _-*    :                   |  ,   : ####");
 System.out.println("##################################  _*                           `*    : ####");
 System.out.println("###########################  __---:                                 ,  ######");
 System.out.println("######################## __**  ___                                ,  ########");
 System.out.println("#################### _-**   -** _                               ,  ##########");
 System.out.println("################### `-_         _                              : ############");
 System.out.println("#####################  **----***   :                          : #############");
 System.out.println("#######################  /          :                        : ##############");
 System.out.println("#####################  /             :                      : ###############");
 System.out.println("###################  /                `                    : ################");
 System.out.println("#################  /                                      : #################");
 System.out.println("-----------------------------------------------------------------------------");
 System.out.println("		               X-Player1    O-player2                             ");
 System.out.println("-----------------------------------------------------------------------------");
System.out.println("Press any numkey To Continue........");
int i = sc.nextInt();



cls();
System.out.println("                     Tic Tac Toe by XII B (CS)(BETA)                   ");
System.out.println(" ");
System.out.println("                     Player1 are the X player.  ");
System.out.println("          Press the number where you want to put an X. ");
System.out.println("                                                        ");
System.out.println("                            7 8 9 ");
System.out.println("                            4 5 6 ");
System.out.println("                            1 2 3 ");
System.out.println("                                                        ");
System.out.println("                                                        ");
System.out.println("             :   :");
System.out.println("           "+a7+" : "+a8+" : "+a9);
System.out.println("         ....:...:....");
System.out.println("           "+a4+" : "+a5+" : "+a6);
System.out.println("         ....:...:....");
System.out.println("           "+a1+" : "+a2+" : "+a3);
System.out.println("             :   :");
i = sc.nextInt();
if(i==7)
{
a7='X';
}
if(i==8)
{
a8='X';
}
if(i==9)
{
a9='X';
}
if(i==4)
{
a4='X';
}
if(i==5)
{
a5='X';
}
if(i==6)
{
a6='X';
}
if(i==1)
{
a1='X';
}
if(i==2)
{
a2='X';
}
if(i==3)
{
a3='X';
}
if(i!=1&&i!=2&&i!=3&&i!=4&&i!=5&&i!=6&&i!=7&&i!=8&&i!=9)
{
System.out.println("Invalid Input");
}





cls();
System.out.println("                     Tic Tac Toe by XII B (CS)(BETA)                   ");
System.out.println(" ");
System.out.println("                     Player2 are the O player.  ");
System.out.println("          Press the number where you want to put an O. ");
System.out.println("                                                        ");
System.out.println("                            7 8 9 ");
System.out.println("                            4 5 6 ");
System.out.println("                            1 2 3 ");
System.out.println("                                                        ");
System.out.println("                                                        ");
System.out.println("             :   :");
System.out.println("           "+a7+" : "+a8+" : "+a9);
System.out.println("         ....:...:....");
System.out.println("           "+a4+" : "+a5+" : "+a6);
System.out.println("         ....:...:....");
System.out.println("           "+a1+" : "+a2+" : "+a3);
System.out.println("             :   :");
i = sc.nextInt();

if(i==7 && a7!='X')
{
a7='O';
}
if(i==8 && a8!='X')
{
a8='O';
}
if(i==9 && a9!='X')
{
a9='O';
}
if(i==4 && a4!='X')
{
a4='O';
}
if(i==5 && a5!='X')
{
a5='O';
}
if(i==6 && a6!='X')
{
a6='O';
}
if(i==1 && a1!='X')
{
a1='O';
}
if(i==2 && a2!='X')
{
a2='O';
}
if(i==3 && a3!='X')
{
a3='O';
}
if(i!=1&&i!=2&&i!=3&&i!=4&&i!=5&&i!=6&&i!=7&&i!=8&&i!=9)
{
System.out.println("Invalid Input");
}



cls();
System.out.println("                     Tic Tac Toe by XII B (CS)(BETA)                   ");
System.out.println(" ");
System.out.println("                     Player1 are the X player.  ");
System.out.println("          Press the number where you want to put an X. ");
System.out.println("                                                        ");
System.out.println("                            7 8 9 ");
System.out.println("                            4 5 6 ");
System.out.println("                            1 2 3 ");
System.out.println("                                                        ");
System.out.println("                                                        ");
System.out.println("             :   :");
System.out.println("           "+a7+" : "+a8+" : "+a9);
System.out.println("         ....:...:....");
System.out.println("           "+a4+" : "+a5+" : "+a6);
System.out.println("         ....:...:....");
System.out.println("           "+a1+" : "+a2+" : "+a3);
System.out.println("             :   :");
i = sc.nextInt();




if(i==7 && a7!='X' && a7!='O' )
{
a7='X';
}
if(i==8 && a8!='X'&& a8!='O' )
{
a8='X';
}
if(i==9 && a9!='X'&& a9!='O' )
{
a9='X';
}
if(i==4 && a4!='X'&& a4!='O' )
{
a4='X';
}
if(i==5 && a5!='X'&& a5!='O' )
{
a5='X';
}
if(i==6 && a6!='X'&& a6!='O' )
{
a6='X';
}
if(i==1 && a1!='X'&& a1!='O' )
{
a1='X';
}
if(i==2 && a2!='X'&& a2!='O' )
{
a2='X';
}
if(i==3 && a3!='X'&& a3!='O' )
{
a3='X';
}
if(i!=1&&i!=2&&i!=3&&i!=4&&i!=5&&i!=6&&i!=7&&i!=8&&i!=9)
{
System.out.println("Invalid Input");
}

cls();
System.out.println("                     Tic Tac Toe by XII B (CS)(BETA)                   ");
System.out.println(" ");
System.out.println("                     Player2 are the O player.  ");
System.out.println("          Press the number where you want to put an O. ");
System.out.println("                                                        ");
System.out.println("                            7 8 9 ");
System.out.println("                            4 5 6 ");
System.out.println("                            1 2 3 ");
System.out.println("                                                        ");
System.out.println("                                                        ");
System.out.println("             :   :");
System.out.println("           "+a7+" : "+a8+" : "+a9);
System.out.println("         ....:...:....");
System.out.println("           "+a4+" : "+a5+" : "+a6);
System.out.println("         ....:...:....");
System.out.println("           "+a1+" : "+a2+" : "+a3);
System.out.println("             :   :");
i = sc.nextInt();
if(i==7 && a7!='X' && a7!='O' )
{
a7='O';
}
if(i==8 && a8!='X'&& a8!='O' )
{
a8='O';
}
if(i==9 && a9!='X'&& a9!='O' )
{
a9='O';
}
if(i==4 && a4!='X'&& a4!='O' )
{
a4='O';
}
if(i==5 && a5!='X'&& a5!='O' )
{
a5='O';
}
if(i==6 && a6!='X'&& a6!='O' )
{
a6='O';
}
if(i==1 && a1!='X'&& a1!='O' )
{
a1='O';
}
if(i==2 && a2!='X'&& a2!='O' )
{
a2='O';
}
if(i==3 && a3!='X'&& a3!='O' )
{
a3='O';
}
if(i!=1&&i!=2&&i!=3&&i!=4&&i!=5&&i!=6&&i!=7&&i!=8&&i!=9)
{
System.out.println("Invalid Input");
}

cls();
System.out.println("                     Tic Tac Toe by XII B (CS)(BETA)                   ");
System.out.println(" ");
System.out.println("                     Player1 are the X player.  ");
System.out.println("          Press the number where you want to put an X. ");
System.out.println("                                                        ");
System.out.println("                            7 8 9 ");
System.out.println("                            4 5 6 ");
System.out.println("                            1 2 3 ");
System.out.println("                                                        ");
System.out.println("                                                        ");
System.out.println("             :   :");
System.out.println("           "+a7+" : "+a8+" : "+a9);
System.out.println("         ....:...:....");
System.out.println("           "+a4+" : "+a5+" : "+a6);
System.out.println("         ....:...:....");
System.out.println("           "+a1+" : "+a2+" : "+a3);
System.out.println("             :   :");
i = sc.nextInt();




if(i==7 && a7!='X' && a7!='O' )
{
a7='X';
}
if(i==8 && a8!='X'&& a8!='O' )
{
a8='X';
}
if(i==9 && a9!='X'&& a9!='O' )
{
a9='X';
}
if(i==4 && a4!='X'&& a4!='O' )
{
a4='X';
}
if(i==5 && a5!='X'&& a5!='O' )
{
a5='X';
}
if(i==6 && a6!='X'&& a6!='O' )
{
a6='X';
}
if(i==1 && a1!='X'&& a1!='O' )
{
a1='X';
}
if(i==2 && a2!='X'&& a2!='O' )
{
a2='X';
}
if(i==3 && a3!='X'&& a3!='O' )
{
a3='X';
}
if(i!=1&&i!=2&&i!=3&&i!=4&&i!=5&&i!=6&&i!=7&&i!=8&&i!=9)
{
System.out.println("Invalid Input");
}
check();

cls();
System.out.println("                     Tic Tac Toe by XII B (CS)(BETA)                   ");
System.out.println(" ");
System.out.println("                     Player2 are the O player.  ");
System.out.println("          Press the number where you want to put an O. ");
System.out.println("                                                        ");
System.out.println("                            7 8 9 ");
System.out.println("                            4 5 6 ");
System.out.println("                            1 2 3 ");
System.out.println("                                                        ");
System.out.println("                                                        ");
System.out.println("             :   :");
System.out.println("           "+a7+" : "+a8+" : "+a9);
System.out.println("         ....:...:....");
System.out.println("           "+a4+" : "+a5+" : "+a6);
System.out.println("         ....:...:....");
System.out.println("           "+a1+" : "+a2+" : "+a3);
System.out.println("             :   :");
i = sc.nextInt();
if(i==7 && a7!='X' && a7!='O' )
{
a7='O';
}
if(i==8 && a8!='X'&& a8!='O' )
{
a8='O';
}
if(i==9 && a9!='X'&& a9!='O' )
{
a9='O';
}
if(i==4 && a4!='X'&& a4!='O' )
{
a4='O';
}
if(i==5 && a5!='X'&& a5!='O' )
{
a5='O';
}
if(i==6 && a6!='X'&& a6!='O' )
{
a6='O';
}
if(i==1 && a1!='X'&& a1!='O' )
{
a1='O';
}
if(i==2 && a2!='X'&& a2!='O' )
{
a2='O';
}
if(i==3 && a3!='X'&& a3!='O' )
{
a3='O';
}
if(i!=1&&i!=2&&i!=3&&i!=4&&i!=5&&i!=6&&i!=7&&i!=8&&i!=9)
{
System.out.println("Invalid Input");
}
check();



cls();
System.out.println("                     Tic Tac Toe by XII B (CS)(BETA)                   ");
System.out.println(" ");
System.out.println("                     Player1 are the X player.  ");
System.out.println("          Press the number where you want to put an X. ");
System.out.println("                                                        ");
System.out.println("                            7 8 9 ");
System.out.println("                            4 5 6 ");
System.out.println("                            1 2 3 ");
System.out.println("                                                        ");
System.out.println("                                                        ");
System.out.println("             :   :");
System.out.println("           "+a7+" : "+a8+" : "+a9);
System.out.println("         ....:...:....");
System.out.println("           "+a4+" : "+a5+" : "+a6);
System.out.println("         ....:...:....");
System.out.println("           "+a1+" : "+a2+" : "+a3);
System.out.println("             :   :");
i = sc.nextInt();




if(i==7 && a7!='X' && a7!='O' )
{
a7='X';
}
if(i==8 && a8!='X'&& a8!='O' )
{
a8='X';
}
if(i==9 && a9!='X'&& a9!='O' )
{
a9='X';
}
if(i==4 && a4!='X'&& a4!='O' )
{
a4='X';
}
if(i==5 && a5!='X'&& a5!='O' )
{
a5='X';
}
if(i==6 && a6!='X'&& a6!='O' )
{
a6='X';
}
if(i==1 && a1!='X'&& a1!='O' )
{
a1='X';
}
if(i==2 && a2!='X'&& a2!='O' )
{
a2='X';
}
if(i==3 && a3!='X'&& a3!='O' )
{
a3='X';
}
if(i!=1&&i!=2&&i!=3&&i!=4&&i!=5&&i!=6&&i!=7&&i!=8&&i!=9)
{
System.out.println("Invalid Input");
}
check();
cls();
System.out.println("                     Tic Tac Toe by XII B (CS)(BETA)                   ");
System.out.println(" ");
System.out.println("                     Player2 are the O player.  ");
System.out.println("          Press the number where you want to put an O. ");
System.out.println("                                                        ");
System.out.println("                            7 8 9 ");
System.out.println("                            4 5 6 ");
System.out.println("                            1 2 3 ");
System.out.println("                                                        ");
System.out.println("                                                        ");
System.out.println("             :   :");
System.out.println("           "+a7+" : "+a8+" : "+a9);
System.out.println("         ....:...:....");
System.out.println("           "+a4+" : "+a5+" : "+a6);
System.out.println("         ....:...:....");
System.out.println("           "+a1+" : "+a2+" : "+a3);
System.out.println("             :   :");
i = sc.nextInt();
if(i==7 && a7!='X' && a7!='O' )
{
a7='O';
}
if(i==8 && a8!='X'&& a8!='O' )
{
a8='O';
}
if(i==9 && a9!='X'&& a9!='O' )
{
a9='O';
}
if(i==4 && a4!='X'&& a4!='O' )
{
a4='O';
}
if(i==5 && a5!='X'&& a5!='O' )
{
a5='O';
}
if(i==6 && a6!='X'&& a6!='O' )
{
a6='O';
}
if(i==1 && a1!='X'&& a1!='O' )
{
a1='O';
}
if(i==2 && a2!='X'&& a2!='O' )
{
a2='O';
}
if(i==3 && a3!='X'&& a3!='O' )
{
a3='O';
}
if(i!=1&&i!=2&&i!=3&&i!=4&&i!=5&&i!=6&&i!=7&&i!=8&&i!=9)
{
System.out.println("Invalid Input");
}
check();

cls();
System.out.println("                     Tic Tac Toe by XII B (CS)(BETA)                   ");
System.out.println(" ");
System.out.println("                     Player1 are the X player.  ");
System.out.println("          Press the number where you want to put an X. ");
System.out.println("                                                        ");
System.out.println("                            7 8 9 ");
System.out.println("                            4 5 6 ");
System.out.println("                            1 2 3 ");
System.out.println("                                                        ");
System.out.println("                                                        ");
System.out.println("             :   :");
System.out.println("           "+a7+" : "+a8+" : "+a9);
System.out.println("         ....:...:....");
System.out.println("           "+a4+" : "+a5+" : "+a6);
System.out.println("         ....:...:....");
System.out.println("           "+a1+" : "+a2+" : "+a3);
System.out.println("             :   :");
i = sc.nextInt();




if(i==7 && a7!='X' && a7!='O' )
{
a7='X';
}
if(i==8 && a8!='X'&& a8!='O' )
{
a8='X';
}
if(i==9 && a9!='X'&& a9!='O' )
{
a9='X';
}
if(i==4 && a4!='X'&& a4!='O' )
{
a4='X';
}
if(i==5 && a5!='X'&& a5!='O' )
{
a5='X';
}
if(i==6 && a6!='X'&& a6!='O' )
{
a6='X';
}
if(i==1 && a1!='X'&& a1!='O' )
{
a1='X';
}
if(i==2 && a2!='X'&& a2!='O' )
{
a2='X';
}
if(i==3 && a3!='X'&& a3!='O' )
{
a3='X';
}
if(i!=1&&i!=2&&i!=3&&i!=4&&i!=5&&i!=6&&i!=7&&i!=8&&i!=9)
{
System.out.println("Invalid Input");
}
check();



cls();
System.out.println("             :   :");
System.out.println("           "+a7+" : "+a8+" : "+a9);
System.out.println("         ....:...:....");
System.out.println("           "+a4+" : "+a5+" : "+a6);
System.out.println("         ....:...:....");
System.out.println("           "+a1+" : "+a2+" : "+a3);
System.out.println("             :   :");
System.out.println("                                                        ");
System.out.println("                                                        ");
System.out.println("Game Draw!!");
System.out.println("Enter any numkey to Exit CMD");

i = sc.nextInt();





for(i=5;i>=3;i++);


}

public static void cls()
{
	try
	{	
		new ProcessBuilder("cmd","/c","cls").inheritIO().start().waitFor();
	}catch(Exception E)
		{
			System.out.println(E);
		}
}

public static void check()
{
Scanner sc = new Scanner(System.in);
int i = 0;
if((a7==a5)&&(a5==a3)&&(a3=='X'))
{
cls();
System.out.println("             :   :");
System.out.println("           "+a7+" : "+a8+" : "+a9);
System.out.println("         ....:...:....");
System.out.println("           "+a4+" : "+a5+" : "+a6);
System.out.println("         ....:...:....");
System.out.println("           "+a1+" : "+a2+" : "+a3);
System.out.println("             :   :");
System.out.println("                                                        ");
System.out.println("                                                        ");
System.out.println("Player1 Won the Match");
System.out.println("Enter any numkey to Exit CMD");
i = sc.nextInt();
}
if((a9==a5)&&(a5==a1)&&(a1=='X'))
{
cls();
System.out.println("             :   :");
System.out.println("           "+a7+" : "+a8+" : "+a9);
System.out.println("         ....:...:....");
System.out.println("           "+a4+" : "+a5+" : "+a6);
System.out.println("         ....:...:....");
System.out.println("           "+a1+" : "+a2+" : "+a3);
System.out.println("             :   :");
System.out.println("                                                        ");
System.out.println("                                                        ");
System.out.println("Player1 Won the Match");
System.out.println("Enter any numkey to Exit CMD");
i = sc.nextInt();
}
if((a7==a4)&&(a4==a1)&&(a1=='X'))
{
cls();
System.out.println("             :   :");
System.out.println("           "+a7+" : "+a8+" : "+a9);
System.out.println("         ....:...:....");
System.out.println("           "+a4+" : "+a5+" : "+a6);
System.out.println("         ....:...:....");
System.out.println("           "+a1+" : "+a2+" : "+a3);
System.out.println("             :   :");
System.out.println("                                                        ");
System.out.println("                                                        ");
System.out.println("Player1 Won the Match");
System.out.println("Enter any numkey to Exit CMD");
i = sc.nextInt();
}
if((a8==a5)&&(a5==a2)&&(a2=='X'))
{
cls();
System.out.println("             :   :");
System.out.println("           "+a7+" : "+a8+" : "+a9);
System.out.println("         ....:...:....");
System.out.println("           "+a4+" : "+a5+" : "+a6);
System.out.println("         ....:...:....");
System.out.println("           "+a1+" : "+a2+" : "+a3);
System.out.println("             :   :");
System.out.println("                                                        ");
System.out.println("                                                        ");
System.out.println("Player1 Won the Match");
System.out.println("Enter any numkey to Exit CMD");
i = sc.nextInt();
}
if((a9==a6)&&(a6==a3)&&(a3=='X'))
{
cls();
System.out.println("             :   :");
System.out.println("           "+a7+" : "+a8+" : "+a9);
System.out.println("         ....:...:....");
System.out.println("           "+a4+" : "+a5+" : "+a6);
System.out.println("         ....:...:....");
System.out.println("           "+a1+" : "+a2+" : "+a3);
System.out.println("             :   :");
System.out.println("                                                        ");
System.out.println("                                                        ");
System.out.println("Player1 Won the Match");
System.out.println("Enter any numkey to Exit CMD");
i = sc.nextInt();
}
if((a7==a8)&&(a8==a9)&&(a9=='X'))
{
cls();
System.out.println("             :   :");
System.out.println("           "+a7+" : "+a8+" : "+a9);
System.out.println("         ....:...:....");
System.out.println("           "+a4+" : "+a5+" : "+a6);
System.out.println("         ....:...:....");
System.out.println("           "+a1+" : "+a2+" : "+a3);
System.out.println("             :   :");
System.out.println("                                                        ");
System.out.println("                                                        ");
System.out.println("Player1 Won the Match");
System.out.println("Enter any numkey to Exit CMD");
i = sc.nextInt();
}
if((a4==a5)&&(a5==a6)&&(a6=='X'))
{
cls();
System.out.println("             :   :");
System.out.println("           "+a7+" : "+a8+" : "+a9);
System.out.println("         ....:...:....");
System.out.println("           "+a4+" : "+a5+" : "+a6);
System.out.println("         ....:...:....");
System.out.println("           "+a1+" : "+a2+" : "+a3);
System.out.println("             :   :");
System.out.println("                                                        ");
System.out.println("                                                        ");
System.out.println("Player1 Won the Match");
System.out.println("Enter any numkey to Exit CMD");
i = sc.nextInt();
}
if((a1==a2)&&(a2==a3)&&(a3=='X'))
{
cls();
System.out.println("             :   :");
System.out.println("           "+a7+" : "+a8+" : "+a9);
System.out.println("         ....:...:....");
System.out.println("           "+a4+" : "+a5+" : "+a6);
System.out.println("         ....:...:....");
System.out.println("           "+a1+" : "+a2+" : "+a3);
System.out.println("             :   :");
System.out.println("                                                        ");
System.out.println("                                                        ");
System.out.println("Player1 Won the Match");
System.out.println("Enter any numkey to Exit CMD");
i = sc.nextInt();
}

 






if((a7==a5)&&(a5==a3)&&(a3=='O'))
{
cls();
System.out.println("             :   :");
System.out.println("           "+a7+" : "+a8+" : "+a9);
System.out.println("         ....:...:....");
System.out.println("           "+a4+" : "+a5+" : "+a6);
System.out.println("         ....:...:....");
System.out.println("           "+a1+" : "+a2+" : "+a3);
System.out.println("             :   :");
System.out.println("                                                        ");
System.out.println("                                                        ");
System.out.println("Player2 Won the Match");
System.out.println("Enter any numkey to Exit CMD");
i = sc.nextInt();
}
if((a9==a5)&&(a5==a1)&&(a1=='O'))
{
cls();
System.out.println("             :   :");
System.out.println("           "+a7+" : "+a8+" : "+a9);
System.out.println("         ....:...:....");
System.out.println("           "+a4+" : "+a5+" : "+a6);
System.out.println("         ....:...:....");
System.out.println("           "+a1+" : "+a2+" : "+a3);
System.out.println("             :   :");
System.out.println("                                                        ");
System.out.println("                                                        ");
System.out.println("Player2 Won the Match");
System.out.println("Enter any numkey to Exit CMD");
i = sc.nextInt();
}
if((a7==a4)&&(a4==a1)&&(a1=='O'))
{
cls();
System.out.println("             :   :");
System.out.println("           "+a7+" : "+a8+" : "+a9);
System.out.println("         ....:...:....");
System.out.println("           "+a4+" : "+a5+" : "+a6);
System.out.println("         ....:...:....");
System.out.println("           "+a1+" : "+a2+" : "+a3);
System.out.println("             :   :");
System.out.println("                                                        ");
System.out.println("                                                        ");
System.out.println("Player2 Won the Match");
System.out.println("Enter any numkey to Exit CMD");
i = sc.nextInt();
}
if((a8==a5)&&(a5==a2)&&(a2=='O'))
{
cls();
System.out.println("             :   :");
System.out.println("           "+a7+" : "+a8+" : "+a9);
System.out.println("         ....:...:....");
System.out.println("           "+a4+" : "+a5+" : "+a6);
System.out.println("         ....:...:....");
System.out.println("           "+a1+" : "+a2+" : "+a3);
System.out.println("             :   :");
System.out.println("                                                        ");
System.out.println("                                                        ");
System.out.println("Player2 Won the Match");
System.out.println("Enter any numkey to Exit CMD");
i = sc.nextInt();
}
if((a9==a6)&&(a6==a3)&&(a3=='O'))
{
cls();
System.out.println("             :   :");
System.out.println("           "+a7+" : "+a8+" : "+a9);
System.out.println("         ....:...:....");
System.out.println("           "+a4+" : "+a5+" : "+a6);
System.out.println("         ....:...:....");
System.out.println("           "+a1+" : "+a2+" : "+a3);
System.out.println("             :   :");
System.out.println("                                                        ");
System.out.println("                                                        ");
System.out.println("Player2 Won the Match");
System.out.println("Enter any numkey to Exit CMD");
i = sc.nextInt();
}
if((a7==a8)&&(a8==a9)&&(a9=='O'))
{
cls();
System.out.println("             :   :");
System.out.println("           "+a7+" : "+a8+" : "+a9);
System.out.println("         ....:...:....");
System.out.println("           "+a4+" : "+a5+" : "+a6);
System.out.println("         ....:...:....");
System.out.println("           "+a1+" : "+a2+" : "+a3);
System.out.println("             :   :");
System.out.println("                                                        ");
System.out.println("                                                        ");
System.out.println("Player2 Won the Match");
System.out.println("Enter any numkey to Exit CMD");
i = sc.nextInt();
}
if((a4==a5)&&(a5==a6)&&(a6=='O'))
{
cls();
System.out.println("             :   :");
System.out.println("           "+a7+" : "+a8+" : "+a9);
System.out.println("         ....:...:....");
System.out.println("           "+a4+" : "+a5+" : "+a6);
System.out.println("         ....:...:....");
System.out.println("           "+a1+" : "+a2+" : "+a3);
System.out.println("             :   :");
System.out.println("                                                        ");
System.out.println("                                                        ");
System.out.println("Player2 Won the Match");
System.out.println("Enter any numkey to Exit CMD");
i = sc.nextInt();
}
if((a1==a2)&&(a2==a3)&&(a3=='O'))
{
cls();
System.out.println("             :   :");
System.out.println("           "+a7+" : "+a8+" : "+a9);
System.out.println("         ....:...:....");
System.out.println("           "+a4+" : "+a5+" : "+a6);
System.out.println("         ....:...:....");
System.out.println("           "+a1+" : "+a2+" : "+a3);
System.out.println("             :   :");
System.out.println("                                                        ");
System.out.println("                                                        ");
System.out.println("Player2 Won the Match");
System.out.println("Enter any numkey to Exit CMD");
i = sc.nextInt();
}
new jo();
}
}
