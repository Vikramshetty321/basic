package com.basic;
public class products {
String name;
int id;
int noofproducts;
public products(String name, int id, int noofproducts) {
	this.name = name;
	this.id = id;
	this.noofproducts = noofproducts;
}
@Override
public String toString() {
	return "products [name=" + name + ", id=" + id + ", noofproducts=" + noofproducts + "]";
}
@Override
public int hashCode() {
	return 1200;
}
@Override
public boolean equals(Object obj) {
	if(obj instanceof products) {
		products P=(products)obj;
		return this.id==P.id&&this.name==P.name&&this.noofproducts==P.noofproducts;
	}
	return false;
}

public static void main(String[] args) {
	products p1=new products("pant",12,25);
	products p2=new products("pant",13,26);
	System.out.println(p1);
	System.out.println(p2);
	System.out.println(p1.hashCode());
	System.out.println(p2.hashCode());
	System.out.println(p2.equals(p1));
	System.out.println(p1.equals(p2));
	
}
}
