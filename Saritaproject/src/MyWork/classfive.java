package MyWork;

public class classfive {

	public static void main(String[] args) {
   classfive.printbill("parle-g", 24);
	classfive.printbill("parle-g", 24,5 );	
		
		
		
	}		
	public static void printbill(String itemname,int quantity) {
		System.out.println("name of item-"+itemname+"number of quantity - "+quantity);

	}
		public static void printbill(String itemname,int quantity,double priceperunit) {

			System.out.println("name of item-"+itemname);	
			System.out.println("number of quantity-"+quantity);
			System.out.println("price per unit-"+(priceperunit));
			System.out.println("total price unit-"+(quantity*priceperunit));

		}


	}		








