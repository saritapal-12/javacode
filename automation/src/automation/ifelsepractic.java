package automation;


public class ifelsepractic {

	public static void main(String[] args) {
		evenoddd(11 );
		evenoddd(12 );
		evenoddd(19 );
		evenoddd(14 );
		marks(100);
		marks(90);
		marks(80);
		marks(75);
		marks(50);
		marks(40);

	}
	
	
	
		public static void evenoddd(int a) {
		
		
				
		
		if (a % 2==0) {
			
			System.out.println("number is even ="+a);
			}else {
		System.out.println("odd number="+a);
	}
				
		}	
	
	public static void marks(int marks) {
		if(marks>=80) {
			System.out.println("Great B"+marks);
		}else if(marks>=72) {
			System.out.println("Great B"+marks);
		}else if(marks>=45) {
			System.out.println("Great C"+marks);
		
	}	
	}	
	
}
		




	


