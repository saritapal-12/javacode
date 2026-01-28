
public class Traveling {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int hotalprice;
		hotalprice=1200;
		int hotalstay=3;
		int totalhotalprice;
		totalhotalprice=hotalprice*hotalstay;
		System.out.println(totalhotalprice);

		int foodprice;
		foodprice=500;
		int foodday;
		foodday=3;
		int totalfoodprice;
		totalfoodprice=foodprice*foodday;
		System.out.println(totalfoodprice);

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

}
