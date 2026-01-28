package opps;

public class senario8 {

	public static void main(String[] args) {
		senario8 objsen=new senario8();
			objsen.send(10, "xyz");
		
	
	}
		public void send(int a,String b) {
			System.out.println(a);
			System.out.println(b);
		}
		public void send(String a,int b) {
			System.out.println(a);
			System.out.println(b);
	}

}
