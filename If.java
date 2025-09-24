package com.basic;

import java.awt.SystemColor;
import java.util.Scanner;

public class If {
	public static void main(String[]args){
	Scanner fg=new Scanner(System.in);
	System.out.println("enter the number");
	String sc;
	int n=fg.nextInt();
	if(n>=0) { 
	 sc="postive";
	}
	else {
	 sc="nagative";
	}
	System.out.println(n+"is"+sc);
}
}
