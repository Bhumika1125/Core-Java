package com.tnsif.scannerprogram;
import java.util.Scanner;
public class studentdetails {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter Student Name");
	String name=sc.nextLine();
	System.out.println("Enter the roll number");
	int number=sc.nextInt();
    System.out.println("Enter the age");
	int age=sc.nextInt();
    System.out.println("NAME:"+name);		
    System.out.println("ROLL NO:"+number);	
    System.out.println("AGE:"+age);	
}
}
