package automation;

public class Senario3 {

	public static void main(String[] args) {
		x1();
		x2();
		x3() ;
		x4();
	}

	public static void x1() {
		int []age={11,12,13,14,};
		int x=age[1];
		System.out.println(x);
	}		
	public static void x2() {
		double[]items= {34.5,56.8,25.5};	
		double y=items[2];
		System.out.println("the update price of third item is:"+items[2]);
	}
	public static void x3() {
		int []salary= {30000,40000,60000};
		int a1=salary[0];
		int a2=salary[2];
		int totalsalary=a1+a2;
		System.out.println("total and 1st and 3rd emploee-------"+totalsalary);
	}
	public static void x4() {
		int[] marks= {80,90,75,85,70};// english ,hindi,math,science,socialscience.
		int english=marks[0];
		int math=marks[2];
		int totalsub=english+math;
		System.out.println("english and math total marks----------"+totalsub);




	}





}

