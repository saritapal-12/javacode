package opps;

public class calculater {

	public static void main(String[] args) {
		calculater calc=new calculater();
calc.printresult();
	}
public void calculater() {
	printresult();
	this.printresult();
}
public void printresult() {
	System.out.println("result");
}
}
