package automation;

import java.util.ArrayList;

public class Arraylist {

	public static void main(String[] args) {
		ArrayList<String>studentname=new ArrayList();
		studentname.add("kajal");
		studentname.add("sonam");
		studentname.add("sarita");
		studentname.add("kiran");
		studentname.add("sudha");
		for(int i=0;i<studentname.size();i++) {
			String str=studentname.get(i);
			System.out.println(str);
		}
		ArrayList<Double>product=new ArrayList();
		product.add(80.9);
		product.add(70.15);
		product.add(40.2);
		product.add(90.3);
		System.out.println("total number--------"+product.size());
	
		ArrayList<String>table=new ArrayList();
	 table.add("2");
	 table.add("4");
	 table.add("6");
	 table.add("8");
	 table.add("10");
	 table.add("12");
	 table.add("14");
	 table.add("16");
	 table.add("18");
	 table.add("20");
	 
	 for(int i=0;i<10;i++) {
	 String str=table.get(i);
	 System.out.println(str);
	 
	 ArrayList<String>fruit=new ArrayList();
	 fruit.add("Gowava");
	 fruit.add("Banana");
	 fruit.add("mango");
	 fruit.add("Orange");
	 fruit.add("apple");
	 
	 
	 if(fruit.contains("mango")){
		 System.out.println("if mango is present----true");
	 }else{
System.out.println("if mango is present-------false");

ArrayList<Integer>marks=new ArrayList();
marks.add(45);
marks.add(55);
marks.add(40);
marks.add(20);
marks.add(60);
int highest=marks.get(0);
for (int j=0;j<marks.size();j++) {
if(marks.get(j)>highest){
	highest=marks.get(j);
}
	 }
	 
System.out.println("highest");
	 }
	 }
	 }
}
	
	



	
		
	

	
