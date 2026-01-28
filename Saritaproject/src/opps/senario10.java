package opps;

public class senario10 {

	public static void main(String[] args) {
		senario10 objsen=new senario10 ();
		objsen.display(10);
	}

	public void display(int a) {
		System.out.println("int>"+a);
	}


	public void display(int...a) {
		System.out.println("int....>"+a);
	}
}


