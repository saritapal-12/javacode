package parametarpractic;

public class classeight {

	public static void main(String[] args) {
		login("useronly");
		login("user123","sarita123");
		
}

	public static void login(String username) {
	System.out.println("loing failed for user"+username);
		
	}
	
  public static void login(String username,String password) {
	
	System.out.println("login succesfull for user"+username);
	
}
}