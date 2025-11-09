package com.Abstract;

public class ChildInterface implements FullyAbstract{
	public void add(int a,int b) {
	} public void add(int a,int b,int c) {
	}public void sub(int a,int b) {
	}public void mul(int a, int b) {
	}public void div(int a, int b) {
		
	}
	public static void main(String[]args) {
		ChildInterface c1=new ChildInterface();
		c1.add(10, 10);
		c1.add(10,200, 40);
		c1.add(10, 20);
		c1.sub(20, 10);
		c1.div(20, 5);
		c1.mul(5, 50);
	}
	

}
