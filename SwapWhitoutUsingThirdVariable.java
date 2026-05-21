package com.basic;

public class SwapWhitoutUsingThirdVariable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=10;
		int b=12;
		System.out.println("before swapping the value is "+a+","+b);
		a=a+b;
		b=a-b;
		a=a-b;
		System.out.println("after swapping the value is "+a+","+b);
	}

}
