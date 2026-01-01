import java.util.Scanner;
import java.util.StringTokenizer;
public class Main{
  public static void main(String[]args){
  Scanner sc=new Scanner(System.in);
  System.out.println("Enter the integers seperated  by spaces :");
  String str =sc.nextLine();
  StringTokenizer st=new StringTokenizer(str);
  int sum=0;
  while(st.hasMoreTokens())
  {
    String words =st.nextToken();
    int number=Integer.parseInt(words);
    System.out.println("The numbers are :" +number);
     sum+=number;
  }
  System.out.println("The sum of numbers is : " +sum);
  }
}