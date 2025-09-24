package com.basic;

public class Employes1 {
int id;
String name;
double sal;
public Employes1(int id,String name,double sal) {
	this.id=id;
	this.name=name;
	this.sal=sal;
}
@Override
public String toString() {
	System.out.println("emp id:"+this.id);
	System.out.println("emp name:"+this.name);
	System.out.println("emp sal:"+this.sal);
	return "";
}


@Override
public boolean equals(Object obj) {
	
			Employes1 e=(Employes1)obj;
			return this.sal==e.sal;
			}
public static void main(String[]args)
{
	Employes1 e1=new Employes1(123,"vikram",20000);	
	System.out.println(e1);
	Employes1 e2=new Employes1(123,"vlkfjlkfhlkf",30000);	
	System.out.println(e2);
	System.out.println(e1.equals(e2));
	
	
}
}
