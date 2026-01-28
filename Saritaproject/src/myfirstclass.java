
public class myfirstclass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int pulseprice;
		pulseprice=70;

		int milkprice;
		milkprice=90;

		int totalcount;
		totalcount=pulseprice+milkprice;

		double x;
		x=12.5;

		double gst;
		gst=totalcount*x/100;

		double netbill;
		netbill=totalcount+gst;

		 int riceprice;
		 riceprice=100;
		netbill=totalcount+riceprice;
		
		
		System.out.println(netbill);
		
		
	
	}

}
