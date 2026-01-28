package myworker;

public abstract class dataoprater {

	public static void main(String[] args) {
	int value=dataoprater.gatevalue();
	System.out.println("result---"+value);
	}
		public static int gatevalue() {
			int a=70;
			int b=60;
			int c=a+b;
			return c;
			
		}
  public static void printresult(int result) {
 //int result;
	System.out.println("result");
}
}
