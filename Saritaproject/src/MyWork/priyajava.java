package MyWork;

public class priyajava {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     System.out.println();
       hardwareprob();
	}	
	
	  public  static void hardwareprob() {
		int barushprice=80;
		int paintprice=200;
		int petrolprice=100;
		int pipeprice=400;

		int total=barushprice+paintprice+petrolprice+pipeprice;
		int discountpercent=60;
		int discount=total*discountpercent/100;
		int netprice=total-discount;



		System.out.println(netprice);




	}

}		











