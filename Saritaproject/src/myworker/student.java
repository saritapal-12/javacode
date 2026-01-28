package myworker;

public class student {
static String schoolname;

public static void main(String[] args, student studentclass) {

studentclass.studentname1(schoolname);	
studentclass.studentname2(schoolname);
studentclass.stu3(schoolname);
}


public static String getschoolname() {
String schoolname="evs school";
return schoolname;


}
public static void studentname1(String schoolname) {
	String stu1="ravi";
	System.out.println(schoolname);
	System.out.println("schoolname with student name---"+"studentname");
	
}	
	public static void studentname2(String schoolname) {
	String stu2="raj";
	System.out.println(schoolname);
	System.out.println("schoolname with student name---"+stu2);
	}
	public static void stu3(String school) {
		String stu3="rajan";
		System.out.println("schoolname with student name---"+stu3);
	
		
	
	
}
}