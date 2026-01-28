package automation;

public class odd {

	public static void main(String[] args) {
		recursion(21,51);
		recursion1(39,91);
		reversenumber();
	
	}
		public static void recursion(int n,int end) {
			while(n>end) {
				return;
			}
		System.out.println("current number:="+n);
		recursion(n+1,end);
		}
		//////////////////////////////////////////////////////////////
		
		public static void recursion1 (int start,int close) {
			while(start>close) {
				return;
			
			}
			System.out.println("number:"+start);
			recursion(start+1,close);
		}
        /////////////////////////////////////////////////////////////
	
		public static void reversenumber() {
			int number=123456;
			int old=number;
			int revnumber=0;
			
			while(number!=0) {
				int remaindor=number%10;
				revnumber=revnumber*10+remaindor;
				number=number/10;
			}
			System.out.println("original number:"+old);
			System.out.println("reverse number:"+revnumber);
			
			}
}
		
		
		
		
		

	
		
		
		
		
		
		
		
		
		
		
		
	
		
		
		
		

