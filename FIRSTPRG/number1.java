package FIRSTPRG;


import java.util.*;

public class number1{
   public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.println(" enter number 1:");
    int n=sc.nextInt();
    System.out.println("enter number 2:");
    int p=sc.nextInt();
    float mean=(n+p)/2;
    System.out.println("mean of 2 numbers" +mean);
   }
}
