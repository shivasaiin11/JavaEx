package com.utility;

public class CalcApp {
	void sum (int a,int b) {
		System.out.println("Sum:"+(a+b));
			}
	void sum (int a,int b,int c) {
		System.out.println("Sum:"+(a+b+c));
		
	}
	double sum (double a, double b) {
		System.out.println("Sum:"+(a+b));
		return a+b;
	}
	public static void main(String[] args) {
		CalcApp calc= new CalcApp();
		calc.sum(20,30);
		calc.sum(70,80,90);
		calc.sum(34.0,40.12);
		//calc.sum(4,3,4,5);
		double s=calc.sum(34.0, 40.12);
		System.out.print(s);
	}
	

}
