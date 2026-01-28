package automation;

import java.util.Scanner;

public class swichcase {

	public static void main(String[] args) {
		
		System.out.println("please enter your choice number R/B/G/");
		Scanner sc =new Scanner(System.in);
		
		int choice=sc.nextInt();
		switch(choice) {
		
		case 1:
		System.out.println("it is Red");
		System.out.println(" Red is to stop");
		
		case 2:
		System.out.println("it is Black");
		System.out.println(" Black is to Ready");
		
		case 3:
		System.out.println("it is Green");
		System.out.println("Green is to go");
		
		
		
		
		
		}
		
	}

}
