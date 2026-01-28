package MyWork;

public class classtwo {

	public static void main(String[] args) {
		
		studentinfo(101);
		studentinfo(102,"john doe");
		
	}	
		
		public static void studentinfo(int rollnumber) {
       System.out.println("roll number:," +rollnumber+",name:+name");
	}
  public static void studentinfo(int rollnumber,String name) {
	  
	    System.out.println("rollnumber:"+rollnumber+",name:+name");
  }
}
