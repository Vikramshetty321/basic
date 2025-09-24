package com.basic;

import javax.crypto.spec.DHPublicKeySpec;

public class Pen {
	double price;

	public Pen(double price) {
		this.price=price;
	}

	@Override
	public String toString() {
		return "Pen [price=" + price + "]";
	}

	@Override
	public boolean equals(Object obj) {
		if (obj instanceof Pen)
		{
			Pen p=(Pen)obj;
			return this.price==p.price;
		}
			return false;
	}
	public int hashcode() {
		return 100;
		
	}
			
		
	public static void main(String[] args) {
		Pen p1=new Pen(25.00);
		Pen p2=new Pen(25.00);
		System.out.println(p1);		
		System.out.println(p2);		
		System.out.println(p2.hashcode());		
		//System.out.println(p2.equals(p1));	
		
	}
	
	

}
