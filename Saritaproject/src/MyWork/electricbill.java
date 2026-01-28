
package MyWork;

public class electricbill {
	
	public static int getunitcharge() {
	int amount=250;
	int	returnp= 250;
	
	return returnp;
		
	}
	
	public static void printtotalbill(int getunitcharge) {
		
		System.out.println("tatal bill is "+getunitcharge);
	}	
		
	public static void sendnotificatoin(int getunitcharge) {
	System.out.println("sms sent:your bill of"+"getunitcharge"+"is generated");	
	}
	public static void generaterecipt(int getunitcharge) {
	System.out.println("reciept generate:amount paid"+getunitcharge);
		
	}	
public static void generatereciept(int getunitcharge) {
	System.out.println("reciept generated :amonut paid"+"getunicharge");
	
}	
	public static void applytex(int getunitcharge) {
		System.out.println("gst(18%) applies"+getunitcharge*18/100);
	}
	
	public static void main(String[]args) {

	int a=getunitcharge();
	printtotalbill(a);
	sendnotificatoin(a);
	generaterecipt(a);	
	 applytex(a);	
		
		
	}	
		
		
		
}	
		
		
		
		
		
	
	
	
