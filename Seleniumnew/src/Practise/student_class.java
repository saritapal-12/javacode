package Practise;

import java.beans.Statement;

public class student_class {
	String name;
	int age;
	
	public static void main(String[] args) {
	 student_class S1 = new student_class();
	 S1.name="Aman"; 
	 S1.age=17;
	 student_class S2 = new student_class();
	 S2.name="Riya";
	 S2.age=21;
	 
	 System.out.println("student  1  -  "+S1.name+" age "+S1.age);
	 System.out.println("student  2  -   "+S2.name+" age "+S2.age);
	
	
		

	}

}
