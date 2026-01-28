
 public class practice {

	public static void main(String[] args) {
	//travelling();

	shopping();
//	
 //  marketing();
	}

	public static void travelling() {
		int hotalprice;
		hotalprice=1200;
		int hotalstay=3;
		int totalhotalprice;
		totalhotalprice=hotalprice*hotalstay;
		System.out.println("  total hotal price"+totalhotalprice);

		int foodprice;
		foodprice=500;
		int foodday;
		foodday=3;
		int totalfoodprice;
		totalfoodprice=foodprice*foodday;
		System.out.println(" total food price "+totalfoodprice);

		int localtransport;
		localtransport=300;
		int localtransportdaycount;
		localtransportdaycount=3;
		int totaltransportprice;
		totaltransportprice=localtransport*localtransportdaycount;


		int totalamount;
		totalamount=totalhotalprice+totalfoodprice+totaltransportprice;

		int discount;
		discount=80;
		int payofcompany;
		payofcompany=totalamount*80/100;
		int f;
		f=totalamount=payofcompany;
		System.out.println(f);

	}
	public static void shopping() {

		int shirtprice;
		shirtprice=500;
		int totalshirt;
		totalshirt=6;
		int totalshirtprice;
		totalshirtprice=shirtprice*totalshirt;
		System.out.println(totalshirtprice);

		int jenseprice;
		jenseprice=800;
		int totaljense;
		totaljense=5;
		int totaljenseprice;
		totaljenseprice=jenseprice*totaljense;
		int total;
		total=jenseprice+totalshirtprice;
		System.out.println(total);
	}


	public static void  marketing()  {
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
		System.out.println(pulseprice+milkprice+riceprice);

	}


public static void mysecondclass(){ 	  
	int hotalprice;
	hotalprice=1400;
	int hotalstay;
	hotalstay=4;
	int totalhotalprice;
	totalhotalprice=hotalprice*hotalstay;

	double foodprice;
	foodprice=13.45;
	int foodday;
	foodday=4;
	double totalfoodprice;
	totalfoodprice=foodprice*foodday;

	int localtransport;
	localtransport=400;
	int localtransportdaycount;
	localtransportdaycount=4;
	int totaltransportprice;
	totaltransportprice=localtransport*localtransportdaycount;



	int totalamount;
	totalamount=totalhotalprice+totaltransportprice;

	int discount;
	discount=95;
	int payofcompany;
	payofcompany=totalamount*95/100;
	int f;
	f=totalamount-payofcompany;

	System.out.println(f);
    		  
}
}




