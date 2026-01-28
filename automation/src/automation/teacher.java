package automation;

public class teacher {

	public static String collagename;
    String studentname;
    public teacher(String name) {
    	this.studentname=name;
    	System.out.println(this.studentname);
    }
    public static void main(String[] args) {
    	new teacher("kajal");
    	new teacher("riya");
    	new teacher("soni");
    	


	}

}
