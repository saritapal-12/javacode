package automation;

public class student {

public String schoolname="EVA";
public String studentname;

	//5 studentname sarita,sunita,soni,pooja,dipa

	public static void main(String[] args) {
		student stu1=new student();
		stu1.studentname="sarita";
		stu1.student();
		student stu2=new student();
		stu2.studentname="sunita";
		stu2.student();
		student stu3=new student();
		stu3.studentname="soni";
		stu3.student();
		student stu4=new student();
		stu4.studentname="pooja";
		stu4.student();
		student stu5=new student();
		stu5.studentname="dipa";
	     stu5.student();	
	}
		public void student() {
			System.out.println(studentname);
		}
			
		
		
		

	}


