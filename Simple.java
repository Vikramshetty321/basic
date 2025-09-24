package com.basic;

import java.util.Scanner;

public class Simple {
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the priciple");
		double p = sc.nextDouble();
		System.out.println("enter the time");
		double r = sc.nextDouble();
		System.out.println("enter the rate");
		double t = sc.nextDouble();
		double s=(p*t*r/100);
		System.out.println("the principle"+s);
	}

}
