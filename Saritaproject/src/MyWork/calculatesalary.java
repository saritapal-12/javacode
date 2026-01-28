package MyWork;

public class calculatesalary {

	public static void main(String[] args) {

		calculatesalary.salary(2000);
		calculatesalary.salary(2000,500);

	}
	public static void salary(int basicsalary ) {

		System.out.println(basicsalary); 
	}
	public static void salary(int basicsalary,int bonus) {

		System.out.println(bonus);
		int total= basicsalary+bonus;    
		System.out.println(total);

	}

}

