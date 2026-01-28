package automation;

import java.util.ArrayList;

public class list {

	private static final String Third = null;

	public static void main(String[] args) {
		
		ArrayList<String>arlist=new ArrayList();
		arlist.add("java");
		arlist.add("selenium");
     	arlist.add("python");
     	
     	System.out.println("collection of data in arraylist ----"+arlist);
     	String dat=arlist.get(1);
     	System.out.println(dat);
     	 String third=arlist.remove(1);
     	
     	
     	
		
		System.out.println();
		System.out.println("after removing collection of data in arraylist-----"+third);
		
//		System.out.println(arlist);
//		String a=arlist.get(3);
//		String third=arlist.remove(3);
//		
//		System.out.println(third);
//		//System.out.println(arlist);
//		
		
		
		
		
		

	}
	}

