package com.tnsif.inheritance;

import com.tnsif.constructor.main;
import java.util.Scanner;
class vehicle1{
	String brand;
	double rentperday;
	public vehicle1(String brand, double rentperday) {
		super();
		this.brand = brand;
		this.rentperday = rentperday;
	}
	void display(){
		System.out.println("Brand:"+brand);
		System.out.println("Rent:"+rentperday);
	}
}
class car extends vehicle1{
	int seatingcapacity;
	public car(String brand, double rentperday, int seatingcapacity) {
		super(brand, rentperday);
		this.seatingcapacity = seatingcapacity;
	}
void calculaterent(int day) {
	double total=rentperday*day;
	
	System.out.println("RENTAL DETAILS");
	System.out.println("seating capacity:"+seatingcapacity);
	System.out.println("Rental days:"+day);
	System.out.println("Total Rent: "+total);
}
}
public class vehicle {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Vehicle Brand");
		String brand=sc.nextLine();
		System.out.println("Enter rent per day");
		double rent=sc.nextDouble();
	    System.out.println("Enter Seating capacity");
	    int seats=sc.nextInt();
	    System.out.println("Enter rental days");
	    int day=sc.nextInt();
	    
	    car c=new car(brand,rent,seats);
	    c.calculaterent(day);
	
	}

}
