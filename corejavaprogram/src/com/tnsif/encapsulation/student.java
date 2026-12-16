package com.tnsif.encapsulation;

 class test {
private String name;
private int age;
public void displaydetails() {
	name="Rahul";
	age=8;
	
	System.out.println("Name:"+name);
	System.out.println("Age:"+age);
}
}
public class student{
	public static void main(String[] args) {
		test t=new test();
		t.displaydetails();
	}
}


