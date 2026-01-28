package automation;

import java.util.Scanner;

import org.openqa.selenium.chrome.ChromeDriver;

public class Testcaseautomate {

	public static void main(String[] args) {
		Testcaseautomate ab=new Testcaseautomate();
		ab.equal();
		 weekkly ();
		ab.studentmarks(); 
		ab.marks();
		 
		 ChromeDriver driver=new ChromeDriver();
		driver.get("http://localhost:8888");
		String name1="Admin";
		String name2="admin";
		if(name2.equalsIgnoreCase(name2)) {
			System.out.println("if name case same then--password");

		}else {
			System.out.println("if same case not failed");
		}
	}
	public void equal() {
		String name="test@Gmail.com";
		String name1="Test@Gmail.com";
		if (name.equals(name1)) {
			System.out.println("passed");
		}else {
			System.out.println("failed");
		}
		if(name1.equalsIgnoreCase(name1)) {
			System.out.println("passed");
		}
		else {
			System.out.println("failed");
		}
	}
	public void studentmarks() {
	int studenttotalmarks=80;
	if(studenttotalmarks>100) {	
	System.out.println("congratulation   >  student   - pass");
	
	}else {
	System.out.println("so sad student   - failed ");
	}
	
	}	
		public void marks() {
		Scanner sc=new Scanner(System.in);
	System.out.println("enter your marks   - ");
	int marks=sc.nextInt();
	int marks2=100;
	if (marks>=marks2) {
	System.out.println("congratulation dear student you are -  ");	
		}else {
		System.out.println("so sad dear student you are failed");
		}
		}
	
	public static void weekkly () {
			String actual_weekdays="monday";
			if(actual_weekdays.equalsIgnoreCase("monday")) {
				System.out.println("week days--work hard");
			}

			else{

				System.out.println("weak days holidays---relax");	
			}	
		}	

	}	
