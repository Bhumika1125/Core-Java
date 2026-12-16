package com.tnsif.constructor;

 class mobile1{
	String brand;
	String model;
	double price;
	
	mobile1(String b,String m,double p){
		brand=b;
		model=m;
		price=p;
	}
void display(){
	System.out.println("Brand"+brand+"\n"+"Model:"+model+"\n"+"Price:"+price);
}
}
public class paramtereizedconstructor{
	public static void main(String[] args) {
		mobile1 m=new mobile1("Samsung","Galaxy m14",12500);
		mobile1 m1=new mobile1("Samsung","Galaxy s26",150000);
		m.display();
		m1.display();
	}
}
