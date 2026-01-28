package opps;

public class child1 extends parents2{
	int value=1000;
	public static void main(String[] args) {
	child1 chld=new child1();
	chld.cheakvalue();
		

	
	}
public void cheakvalue() {
	System.out.println(value);
	System.out.println(this.value);
    System.out.println(super.value);
}


}
