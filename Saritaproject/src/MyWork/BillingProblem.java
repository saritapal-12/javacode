package MyWork;

public class BillingProblem {
	
	
public static void main(String[] args) {
	System.out.println();

}



public static void Saritaa() {

		shop();
	hotalbill();
	int ticketprice;
ticketprice=250;
int ticketbooking;
ticketbooking=5;
int totalticketprice;
totalticketprice=ticketprice*ticketbooking;


int snackworth;
snackworth=6;

int discount;
discount=300;
int netprice;
int discountprice;
discountprice=totalticketprice+snackworth*discount/100;
netprice=totalticketprice-discountprice;
System.out.println(netprice);
}
public static void shop() {
	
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

public static void hotalbill (){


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




