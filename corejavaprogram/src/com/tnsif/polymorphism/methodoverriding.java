package com.tnsif.polymorphism;

class payment{
	void makepayment() {
		System.out.println("Processing Payment");
	}
}
class upi extends payment{

	@Override
	void makepayment() {
		System.out.println("Processing through UPI");
	}
}
class creditcard extends payment{

	@Override
	void makepayment() {
		System.out.println("Processing through credit card");
	}	
}
public class methodoverriding {
public static void main(String[] args) {
	payment p;
	p=new upi();
	p.makepayment();
	p=new creditcard();
	p.makepayment();	
}
}
