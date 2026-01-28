package automation;

import java.util.Scanner;

public class dowhilepractice {

	public static void main(String[] args) {
	String Y_N="";
	Scanner sc=new Scanner(System.in);
do {

	System.out.println("Please enter your name");
	String str=sc.nextLine();
	System.out.println("Hello "+str+" your welcome");
	String str1=sc.nextLine();
	System.out.println("Please enter your School name");
	String str2=sc.nextLine();
	System.out.println("your School  name is"+  str+"  and");
	System.out.println("please enter your Roll No.");
	String str3=sc.nextLine();
	System.out.println("your Roll No.   "+str2);
	
	System.out.println("Do you want to enter another name Y/N ?");
	Y_N=sc.nextLine();

}while(Y_N.equalsIgnoreCase("Yes"));
System.out.println("Good Bye !!!");

	}

}
