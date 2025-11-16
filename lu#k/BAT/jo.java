import java.io.IOException;
import java.util.*;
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
 System.out.println("##[        XI B(Computer Science Batch)           ]#####  _-*       )  ######");
 System.out.println("##[       Special Thanks To Savitha Teacher       ]### _-*          |  ######");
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
System.out.println("CHOOSE MODE");
System.out.println("1.Vs COM");
System.out.println("2.2 player");
int w=sc.nextInt();
if(w==1)
{
cls();
displa1();
inputx();



cls();
displa2();
inputo();



cls();
displa1();
inputx1();

cls();
displa2();
inputo();

cls();
displa1();
inputx2();
check();

cls();
displa2();
inputo();
check();



cls();
displa1();
inputx3();
check();


cls();
displa2();
inputo();
check();

cls();
displa1();
inputx4();
check();
}
else
{
cls();
displa1();
inputy();



cls();
displa2();
inputo();



cls();
displa1();
inputy();

cls();
displa2();
inputo();

cls();
displa1();
inputy();
check();

cls();
displa2();
inputo();
check();



cls();
displa1();
inputy();
check();


cls();
displa2();
inputo();
check();

cls();
displa1();
inputy();
check();
}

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
{System.out.println();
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
System.out.println("X WON!!!!");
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
System.out.println("X WON!!!!");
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
System.out.println("X WON!!!!");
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
System.out.println("X WON!!!!");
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
System.out.println("X WON!!!!");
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
System.out.println("X WON!!!!");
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
System.out.println("X WON!!!!");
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
System.out.println("X WON!!!!");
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

}
static void inputo()
{
Scanner sc = new Scanner(System.in);
int i = sc.nextInt();

if(i==7)
{
	if((a7=='O')||(a7=='X'))
	{
	fake1();
	}
a7='O';
}


if(i==8)
{
	if((a8=='O')||(a8=='X'))
	{
	fake1();
	}
a8='O';
}


if(i==9)
{
	if((a9=='O')||(a9=='X'))
	{
	fake1();
	}
a9='O';
}


if(i==4)
{
	if((a4=='O')||(a4=='X'))
	{
	fake1();
	}
a4='O';
}


if(i==5)
{
	if((a5=='O')||(a5=='X'))
	{
	fake1();
	}
a5='O';
}


if(i==6)
{
	if((a6=='O')||(a6=='X'))
	{
	fake1();
	}
a6='O';
}


if(i==1)
{
	if((a1=='O')||(a1=='X'))
	{
	fake1();
	}
a1='O';
}
if(i==2)
{
	if((a2=='O')||(a2=='X'))
	{
	fake1();
	}
a2='O';
}
if(i==3)
{
	if((a3=='O')||(a3=='X'))
	{
	fake1();
	}
a3='O';
}
}

static void inputx()
{
a1='X';
}

static void inputx1()
{
if(a9!='O')
a9='X';
else
a7='X';
}

static void inputx2()
{
if(a7=='X')
{
if(a4!='O')
a4='X';
else
a3='X';
}
else if(a9=='X')
{
if(a5!='O')
{
a5='X';
}
else if(a3=='O')
{
a7='X';
}
else if(a6=='O')
{
a4='X';
}
else if(a4=='O')
{
a6='X';
}
else if(a2=='O')
{
a8='X';
}
else
{
a3='X';
}
}

}
static void inputx3()
{
if(a7=='X'&&a3=='X')
{
if(a5=='O')
a2='X';
else
a5='X';
}
else if(a7=='X')
{
if(a8=='O')
a4='X';
else
a8='X';
}
else if(a5=='O'&&a3=='O')
{
a7='X';
}
else if(a5=='O'&&a7=='O')
{
a3='X';
}

else if(a9=='X'&&a3=='X'&&a7=='O')
{
if(a6=='O')
a2='X';
else
a6='X';
}
else if(a9=='X'&&a3=='X'&&a7!='O')
{
a7='X';

}
}
static void inputx4()
{

}



static void inputy()
{
Scanner sc = new Scanner(System.in);
int i = sc.nextInt();
if(i==7)
{
	if((a7=='O')||(a7=='X'))
	{
	fake2();
	}
a7='X';
}


if(i==8)
{
	if((a8=='O')||(a8=='X'))
	{
	fake2();
	}
a8='X';
}


if(i==9)
{
	if((a9=='O')||(a9=='X'))
	{
	fake2();
	}
a9='X';
}


if(i==4)
{
	if((a4=='O')||(a4=='X'))
	{
	fake2();
	}
a4='X';
}


if(i==5)
{
	if((a5=='O')||(a5=='X'))
	{
	fake2();
	}
a5='X';
}


if(i==6)
{
	if((a6=='O')||(a6=='X'))
	{
	fake2();
	}
a6='X';
}


if(i==1)
{
	if((a1=='O')||(a1=='X'))
	{
	fake2();
	}
a1='X';
}
if(i==2)
{
	if((a2=='O')||(a2=='X'))
	{
	fake2();
	}
a2='X';
}
if(i==3)
{
	if((a3=='O')||(a3=='X'))
	{
	fake2();
	}
a3='X';
}
}

static void fake1()
{
Scanner sc = new Scanner(System.in);
System.out.println("The Box already conatins Elements Invalid Move");
System.out.println("Player 1 Wins the Match");
System.out.println("Press any key to exit......");
int i = sc.nextInt();
}


static void fake2()
{
Scanner sc = new Scanner(System.in);
System.out.println("The Box already conatins Elements Invalid Move");
System.out.println("Player 2 Wins the Match");
System.out.println("Press any key to exit......");
int i = sc.nextInt();
}


















static void displa1()
{
System.out.println("                     Tic Tac Toe by Abhiram(BETA)                   ");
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
}
static void displa2()
{
System.out.println("                     Tic Tac Toe by Abhiram(BETA)                   ");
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
}


static void displap()
{
System.out.println("                     Tic Tac Toe by Abhiram(BETA)                   ");
System.out.println(" ");
System.out.println("                     Player is the O player.  ");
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
}
static void displac()
{
System.out.println("                     Tic Tac Toe by Abhiram(BETA)                   ");
System.out.println(" ");
System.out.println("                 computer(JAVA) is the X player.  ");
System.out.println("                                                        ");
System.out.println("                                                        ");
System.out.println("                                                        ");
System.out.println("             :   :");
System.out.println("           "+a7+" : "+a8+" : "+a9);
System.out.println("         ....:...:....");
System.out.println("           "+a4+" : "+a5+" : "+a6);
System.out.println("         ....:...:....");
System.out.println("           "+a1+" : "+a2+" : "+a3);
System.out.println("             :   :");
}

static void computer1()
{
a7='X';
displac();
cls();

displap();
inputo();
cls();

if(a8=='O'||a9=='O'||a6=='O'||a2=='O'||a3=='O') //JAVA MOVE
{
a1='X';
}
else if(a4=='O'||a1=='O')
{
a9='X';
}
else
{
a3='X';
}                                              //JAVA MOVE END



displa2();
inputo();
cls();


}
























}
