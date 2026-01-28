package myworkerr;

public class foorloop {

	public static void main(String[] args) {
		//pattern 1:stars squars
		for (int i=1;i<=4;i++) {
			for(int j=1;j<=4;j++) {
				System.out.print("*");
			}
			System.out.println();
		}

		System.out.println();
		//pattern 2:same digit per rom(1to4)
		for(int i=1;i<=4;i++) {
			for(int j=1;j<=5;j++) {
				System.out.print(i);
			}	

			System.out.println();
		}			
		System.out.println();
		//pattern 312345 repeated in 4rows
		for(int i=1;i<=4;i++) {
			for(int j=1;j<=5;j++) {
				System.out.print(i);
			}
			System.out.println();
		}
		System.out.println();
		//pattern 4: same digit per row,reversed from 4 to
		for(int i=4;i>=1;i--) {
			for(int j=1;j<=5;j++) {
				System.out.println(i);
			}
			System.out.println();
		}
		System.out.println();
				
		
		
	}
}
