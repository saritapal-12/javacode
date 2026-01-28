package MyWork;

public class collageclass {

	public static int getsemesterfee() {
		int fee=5500;
		return fee;

	}	

	public static void reciept(int getsemesterfee) {
		System.out.println("reciept paid fee:"+getsemesterfee);
	}

	public static void latefine (int getsemsterfee) {
		System.out.println("lete fine fee:getsemesterfee");	

	}	
	public static void schoolarship(int getesemesterfee) {
		System.out.println("scholarship fee:"+"getsemesterfee");	

	}
	public static void emailnotification(int getsemesterfee) {
		System.out.println("emailnotification:"+"getsemesterfee");	

	}
	public static void feesummary(int getsemsterfee) {
		System.out.println("fee summary:"+"getsemesterfee");	

	}	
	public static void main(String[] args) {
		int b=getsemesterfee();

		reciept(b);
		latefine(b);
		schoolarship(b);
		emailnotification(b);
		feesummary(b);
	}	

}
