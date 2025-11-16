/*Write a program to create a two dimensional array of size 4X4
 import java.util.Scanner;
 public class Saddle
 {
 public static void main(String args[])
 {
 Scanner kb=new Scanner(System.in);
i int a[][]=new int[4][4];
for(int i=0;i<4;i++)
 {
 for(int j=0;j<4;j++)
 {
 a[i][j]=kb.nextInt();
 }
 }
int i,j,k,temp,large=0,