package com.tnsif.constructor;

 class mobile {
	String brand;
	String model;
	double price;
	
	mobile(){
		brand="Samsung";
		model="Galaxy m14";
		price=12000;
	}
void display(){
	System.out.println("Brand"+brand+"\n"+"Model:"+model+"\n"+"Price:"+price);
}
}
public class constructordemo{
	public static void main(String[] args) {
		mobile m=new mobile();
		m.display();
	}
}
